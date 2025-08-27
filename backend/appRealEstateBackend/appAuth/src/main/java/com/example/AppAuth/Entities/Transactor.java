package com.example.AppAuth.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Document (value = "transactor")
public class Transactor extends User {

    @Id
    private String id;
    private boolean verified;
    private String verificationCode;
    private boolean subscribed;
    private List<Offer> offers;
}
