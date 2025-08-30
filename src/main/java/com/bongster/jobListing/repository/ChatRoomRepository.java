package com.bongster.jobListing.repository;

import com.bongster.jobListing.model.ChatRoom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface ChatRoomRepository extends MongoRepository<ChatRoom, String> {
    Optional<ChatRoom> findByParticipantIdsContaining(String participantId1, String participantId2);
    List<ChatRoom> findByParticipantIdsContaining(String participantId);
}
