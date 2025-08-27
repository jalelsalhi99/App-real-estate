package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Repository
public class MessageRepo {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void save(Object message) {
        mongoTemplate.save(message);
    }

    public Message findById(String id) {
        return mongoTemplate.findById(id, Message.class);
    }

    public List<Message> findByDiscussionId(String discussionId) {
        return mongoTemplate.find(query(where("discussionId").is(discussionId)), Message.class);
    }

    public  List<Message> findBySenderId(String senderId) {
        return mongoTemplate.find(query(where("senderId").is(senderId)), Message.class);
    }

    public List<Message> findAll() {
        return mongoTemplate.findAll(Message.class);
    }

    public void update(String id, Message newMessage) {
        Message existing = mongoTemplate.findById(id, Message.class);
        if (existing != null) {
            existing.setSenderId(newMessage.getSenderId());
            existing.setDiscussionId(newMessage.getDiscussionId());
            existing.setContent(newMessage.getContent());
            existing.setSentAt(newMessage.getSentAt());
            mongoTemplate.save(existing);
        }
    }

    public void delete(String id) {
        Message message = mongoTemplate.findById(id, Message.class);
        if (message != null) {
            mongoTemplate.remove(message);
        }
    }





}
