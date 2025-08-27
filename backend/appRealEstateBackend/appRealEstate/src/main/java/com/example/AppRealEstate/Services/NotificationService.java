package com.example.AppRealEstate.Services;

import com.example.AppRealEstate.Entities.Notification;
import com.example.AppRealEstate.Repository.NotificationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepo notificationRepo;

    public void saveNotification(Notification notification) {
        notificationRepo.saveNotification(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepo.getAllNotifications();
    }

    public void updateNotification(String id, Notification notification) {
        notificationRepo.updateNotification(id, notification);
    }

    public void deleteNotification(String id) {
        notificationRepo.deleteNotification(id);
    }

    public List<Notification> getNotificationsByTransactorId(String transactorId) {
        return notificationRepo.findByTransactor(transactorId);
    }

}
