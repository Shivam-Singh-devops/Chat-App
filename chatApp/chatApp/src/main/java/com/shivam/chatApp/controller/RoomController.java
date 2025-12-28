package com.shivam.chatApp.controller;

import com.shivam.chatApp.entities.Message;
import com.shivam.chatApp.entities.Room;
import com.shivam.chatApp.repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin("http://localhost:5173")
public class RoomController {
    @Autowired
    private Repo repo;
    //create room
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String RoomId){

        if (repo.findByRoomId(RoomId)!=null){
            //room is already there return
            return ResponseEntity.badRequest().body("Room is already there");
        }else {
            Room room =new Room();
            room.setRoomId(RoomId);
            Room savedRoom=repo.save(room);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
        }
    }


    //get room
    @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(@PathVariable String roomId){
        Room room=repo.findByRoomId(roomId);
        if (room==null){
            return  ResponseEntity.badRequest().body("Room not found!!");
        }
        return ResponseEntity.ok(room);
    }



    //get messages of room

    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(@PathVariable String roomId,
                                                     @RequestParam(value = "page",defaultValue = "0",required = false)int page,
                                                     @RequestParam(value = "size",defaultValue = "20",required = false)int size
    ){
        Room room =repo.findByRoomId(roomId);
        if (room==null){
            return  ResponseEntity.badRequest().build();
        }
        List<Message> messages =room.getMessages();
        int start=Math.max(0,messages.size()-(page+1)*size);
        int end=Math.min(messages.size(),start+size);

        List<Message> paginatedMessage=messages.subList(start,end);
        return ResponseEntity.ok(paginatedMessage);
    }


}
