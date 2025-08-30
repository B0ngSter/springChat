package com.bongster.jobListing.controller;

import com.bongster.jobListing.model.ChatMessage;
import com.bongster.jobListing.model.ChatRoom;
import com.bongster.jobListing.repository.ChatMessageRepository;
import com.bongster.jobListing.repository.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Arrays;
import java.util.Date;
import java.util.Optional;

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private KafkaTemplate<String, ChatMessage> kafkaTemplate;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    private static final String CHAT_TOPIC = "chat_messages";

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        // Extract sender ID from JWT in WebSocket session (to be implemented later)
        // For now, let's assume senderId is part of the payload or a placeholder
        String senderId = (String) headerAccessor.getSessionAttributes().get("username"); // Placeholder

        chatMessage.setSenderId(senderId);
        chatMessage.setTimestamp(new Date());
        chatMessage.setType(ChatMessage.MessageType.CHAT);

        // Find or create chat room
        String recipientId = chatMessage.getRecipientId();
        Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findByParticipantIdsContaining(senderId, recipientId);
        ChatRoom chatRoom;
        if (chatRoomOptional.isEmpty()) {
            chatRoom = new ChatRoom(Arrays.asList(senderId, recipientId));
            chatRoom = chatRoomRepository.save(chatRoom);
        } else {
            chatRoom = chatRoomOptional.get();
        }
        chatMessage.setChatRoomId(chatRoom.getId());

        // Save message to MongoDB
        ChatMessage savedMessage = chatMessageRepository.save(chatMessage);

        // Update last message in chat room
        chatRoom.setLastMessageId(savedMessage.getId());
        chatRoom.setLastMessageTimestamp(savedMessage.getTimestamp().getTime());
        chatRoomRepository.save(chatRoom);

        // Publish message to Kafka
        kafkaTemplate.send(CHAT_TOPIC, savedMessage);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        // Add username in web socket session
        headerAccessor.getSessionAttributes().put("username", chatMessage.getSenderId());

        // Notify other users about new user (optional, for general chat presence)
        // messagingTemplate.convertAndSend("/topic/public", chatMessage);
    }

    @MessageMapping("/chat.typing")
    public void sendTypingIndicator(@Payload ChatMessage chatMessage) {
        // Send typing indicator to the recipient
        messagingTemplate.convertAndSendToUser(
                chatMessage.getRecipientId(), "/queue/typing", chatMessage.getSenderId() + " is typing...");
    }

    @MessageMapping("/chat.readMessage")
    public void readMessage(@Payload ChatMessage chatMessage) {
        // Mark message as read in MongoDB
        Optional<ChatMessage> optionalMessage = chatMessageRepository.findById(chatMessage.getId());
        if (optionalMessage.isPresent()) {
            ChatMessage messageToUpdate = optionalMessage.get();
            if (!messageToUpdate.getReadBy().contains(chatMessage.getSenderId())) {
                messageToUpdate.getReadBy().add(chatMessage.getSenderId());
                chatMessageRepository.save(messageToUpdate);

                // Notify sender that message has been read
                messagingTemplate.convertAndSendToUser(
                        messageToUpdate.getSenderId(), "/queue/readReceipt", messageToUpdate.getId());
            }
        }
    }

    @KafkaListener(topics = CHAT_TOPIC, groupId = "${spring.kafka.consumer.group-id}")
    public void listen(ChatMessage message) {
        // Send message to recipient via WebSocket
        messagingTemplate.convertAndSendToUser(message.getRecipientId(), "/queue/messages", message);
        // Also send to sender's own session to confirm message sent (optional)
        messagingTemplate.convertAndSendToUser(message.getSenderId(), "/queue/messages", message);
    }
}
