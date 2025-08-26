package com.Room.Chat.repositories;

import com.Room.Chat.entities.Message;
import com.Room.Chat.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByRoomOrderByCreatedAtAsc(Room room); // get all messages of a room
}
