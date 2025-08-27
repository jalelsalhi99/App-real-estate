package com.example.AppAuth.Entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Document (value = "offer")
public class Offer {

    @Id
    private String id;
    private String title;
    private Double surface;
    private BigDecimal price;
    private String description;
    private Boolean negotiation;
    private EnumStatus status;
    private String transactorId;
    private List<AttachedFile> attachedFiles;
}
