package com.bongster.jobListing.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "chatRooms")
public class ChatRoom {

    @Id
    private String id; // Unique ID for the chat room

    private List<String> participantIds; // List of user IDs participating in this chat (exactly two for 1-1 chat)
    private String lastMessageId; // ID of the last message sent in this chat room
    private long lastMessageTimestamp; // Timestamp of the last message for sorting conversations

    // Constructors, Getters, and Setters
    public ChatRoom() {}

    public ChatRoom(List<String> participantIds) {
        this.participantIds = participantIds;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getParticipantIds() {
        return participantIds;
    }

    public void setParticipantIds(List<String> participantIds) {
        this.participantIds = participantIds;
    }

    public String getLastMessageId() {
        return lastMessageId;
    }

    public void setLastMessageId(String lastMessageId) {
        this.lastMessageId = lastMessageId;
    }

    public long getLastMessageTimestamp() {
        return lastMessageTimestamp;
    }

    public void setLastMessageTimestamp(long lastMessageTimestamp) {
        this.lastMessageTimestamp = lastMessageTimestamp;
    }
}
