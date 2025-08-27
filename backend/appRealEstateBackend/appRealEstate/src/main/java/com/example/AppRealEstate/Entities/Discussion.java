package com.example.AppRealEstate.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Document (value =  "discussion" )
public class Discussion {

    @Id
    private String id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private OfferDTO offer;
    private BuyerDTO buyer;
    private String sellerId;
    private List<Message> messages;

}