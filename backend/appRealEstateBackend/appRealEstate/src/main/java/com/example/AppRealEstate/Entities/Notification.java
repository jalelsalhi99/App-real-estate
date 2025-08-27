package com.example.AppRealEstate.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;


@AllArgsConstructor
@Data
@NoArgsConstructor
@Document (value = "notification" )
public class Notification {

    @Id
    private String id;
    private String notifType;
    private String object;
    private String message;
    private LocalDate sendDate;
    private String adminId;
    private String transactorId;
}
