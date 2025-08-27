package com.example.AppRealEstate.Entities;

import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@NoArgsConstructor
@Data
@AllArgsConstructor
@Document (value = "admin")
public class Admin extends User{

    @Id
    private String id;
    private String adminRole;
    private List<Notification> notifications;

}


