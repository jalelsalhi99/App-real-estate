package com.example.AppRealEstate.Services;
import com.example.AppRealEstate.Entities.Message;
import com.example.AppRealEstate.Repository.MessageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepo messageRepo;

    public void save(Message message) {
        messageRepo.save(message);
    }

    public Message findById(String id) {
        return messageRepo.findById(id);
    }

    public List<Message> findAll() {
        return messageRepo.findAll();
    }

    public void update(String id, Message updatedMessage) {
        messageRepo.update(id, updatedMessage);
    }

    public void deleteMessageById(String id) {
        messageRepo.delete(id);
    }

    public List<Message> findByDiscussionId(String discussionId) {
        return messageRepo.findByDiscussionId(discussionId);
    }

    public List<Message> findBySenderId(String senderId) {
        return messageRepo.findBySenderId(senderId);
    }
}

