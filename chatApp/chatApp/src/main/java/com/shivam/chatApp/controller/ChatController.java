package com.shivam.chatApp.controller;

import com.shivam.chatApp.entities.Message;
import com.shivam.chatApp.entities.Room;
import com.shivam.chatApp.payload.MessageRequest;
import com.shivam.chatApp.repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
@CrossOrigin("http://localhost:5173")
public class ChatController {
    @Autowired
    private Repo repo;

    //for sending and recieving messages
    @MessageMapping("/sendMessages/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request
    ){
        Room room=repo.findByRoomId(request.getRoomId());

        Message message=new Message();
        message.setContent(request.getContent());
        message.setSender(request.getSender());
        message.setTime(LocalDateTime.now());

        if (room!=null){
            room.getMessages().add(message);
            repo.save(room);

        }else {
            throw new RuntimeException("room not found!!");
        }
        return  message;
    }
}

