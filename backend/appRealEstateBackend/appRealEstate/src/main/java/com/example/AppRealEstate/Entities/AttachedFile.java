package com.example.AppRealEstate.Entities;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Document (value = "attachedFile")
public class AttachedFile {

    @Id
    private String id;
    private String fileName;
    private String offerId;

}
