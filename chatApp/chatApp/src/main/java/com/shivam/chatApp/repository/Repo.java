package com.shivam.chatApp.repository;

import com.shivam.chatApp.entities.Room;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends MongoRepository<Room,String> {

    Room findByRoomId(String RoomId);
}
