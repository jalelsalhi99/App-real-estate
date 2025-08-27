package com.example.AppRealEstate.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document (value = "message")
public class Message {
    @Id
    private String id;
    private String senderId;
    private String discussionId;
    private String content;
    private int temporization;
    private LocalDateTime sentAt;
}

