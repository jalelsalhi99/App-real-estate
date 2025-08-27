package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.Discussion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DiscussionRepo {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void save(Discussion discussion) {
        mongoTemplate.save(discussion);
    }

    public List<Discussion> findAll() {
        return mongoTemplate.findAll(Discussion.class);
    }

    public Discussion findById(String id) {
        return mongoTemplate.findById(id, Discussion.class);
    }

    public void update(String id, Discussion newDiscussion) {
        Discussion existing = mongoTemplate.findById(id, Discussion.class);
        if (existing != null) {
            existing.setBuyer(newDiscussion.getBuyer());
            existing.setSellerId(newDiscussion.getSellerId());
            existing.setOffer(newDiscussion.getOffer());
            existing.setStartDate(newDiscussion.getStartDate());
            existing.setEndDate(newDiscussion.getEndDate());
            existing.setMessages(newDiscussion.getMessages());
            mongoTemplate.save(existing);
        }
    }

    public void delete(String id) {
        Discussion discussion = mongoTemplate.findById(id, Discussion.class);
        if (discussion != null) {
            mongoTemplate.remove(discussion);
        }
    }
}
