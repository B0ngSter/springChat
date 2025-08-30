package com.bongster.jobListing.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Document(collection = "chatMessages")
public class ChatMessage {

    @Id
    private String id; // Unique ID for the message
    private String chatRoomId; // ID of the chat room this message belongs to
    private String senderId; // ID of the user who sent the message
    private String recipientId; // ID of the user who is the direct recipient
    private String content; // The message text
    private Date timestamp; // When the message was sent
    private MessageType type; // e.g., CHAT, JOIN, LEAVE, TYPING, READ
    private List<String> readBy; // List of user IDs who have read this message

    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE,
        TYPING,
        READ
    }

    // Constructors, Getters, and Setters
    public ChatMessage() {}

    public ChatMessage(String chatRoomId, String senderId, String recipientId, String content, MessageType type, Date timestamp) {
        this.chatRoomId = chatRoomId;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.content = content;
        this.type = type;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getChatRoomId() {
        return chatRoomId;
    }

    public void setChatRoomId(String chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(String recipientId) {
        this.recipientId = recipientId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public MessageType getType() {
        return type;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public List<String> getReadBy() {
        return readBy;
    }

    public void setReadBy(List<String> readBy) {
        this.readBy = readBy;
    }
}
