package com.example.AppRealEstate.Repository;

import com.example.AppRealEstate.Entities.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class NotificationRepo {

    @Autowired
    private MongoTemplate mongoTemplate;

    public void saveNotification(Notification notification) {
        mongoTemplate.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return mongoTemplate.findAll(Notification.class);
    }

    public void updateNotification(String id, Notification newNotification) {
        Notification existing = mongoTemplate.findById(id, Notification.class);
        if (existing != null) {
            existing.setNotifType(newNotification.getNotifType());
            existing.setObject(newNotification.getObject());
            existing.setMessage(newNotification.getMessage());
            existing.setSendDate(newNotification.getSendDate());
            existing.setAdminId(newNotification.getAdminId());
            existing.setTransactorId(newNotification.getTransactorId());
            mongoTemplate.save(existing);
        }
    }

    public void deleteNotification(String id) {
        Notification notification = mongoTemplate.findById(id, Notification.class);
        if (notification != null) {
            mongoTemplate.remove(notification);
        }
    }

    public List<Notification> findByTransactor(String transactorId) {
        Query query = new Query(Criteria.where("transactorId").is(transactorId));
        return mongoTemplate.find(query, Notification.class);
    }
}
