package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.Message;
import com.example.AppRealEstate.Services.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/messages")
@CrossOrigin(origins = "http://localhost:4200")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/sendMessage")
    public ResponseEntity<Map<String, String>> create(@RequestBody Message message) {
        messageService.save(message);
        Map<String, String> response = new HashMap<>();
        response.put("message", message.getContent());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/read")
    public List<Message> getAll() {
        return messageService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> getById(@PathVariable("id") String id) {
        Message message = messageService.findById(id);
        return message != null ? ResponseEntity.ok(message) : ResponseEntity.notFound().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable("id") String id, @RequestBody Message message) {
        messageService.update(id, message);
        return ResponseEntity.ok("Message updated successfully.");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMessage(@PathVariable("id") String id) {
        messageService.deleteMessageById(id);
        return ResponseEntity.ok("Message deleted successfully.");
    }

    @GetMapping("/getMessagesByDiscussionId/{discussionId}")
    public List<Message> getMessagesByDiscussionId(@PathVariable("discussionId") String discussionId) {
        return messageService.findByDiscussionId(discussionId);
    }

    @GetMapping("/sender/{senderId}")
    public List<Message> getBySender(@PathVariable("senderId") String senderId) {
        return messageService.findBySenderId(senderId);
    }
}
