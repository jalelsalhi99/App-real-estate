package com.example.AppRealEstate.Controller;

import com.example.AppRealEstate.Entities.Notification;
import com.example.AppRealEstate.Services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/create")
    public void createNotification(@RequestBody Notification notification) {
        notificationService.saveNotification(notification);
    }

    @GetMapping("/read")
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> updateNotification(@PathVariable String id, @RequestBody Notification notification) {
        notificationService.updateNotification(id, notification);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteNotification(@PathVariable String id) {
        notificationService.deleteNotification(id);
    }
    @GetMapping("/read/transactor/{transactorId}")
    public ResponseEntity<?> getNotificationsByTransactor(@PathVariable String transactorId) {
        List<Notification> notifications = notificationService.getNotificationsByTransactorId(transactorId);

        if (notifications.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("Aucune notification trouvée pour ce transactor.");
        }

        return ResponseEntity.ok(notifications);
    }

}
