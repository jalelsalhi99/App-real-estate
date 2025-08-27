package com.example.AppRealEstate.Entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OfferDTO {
    private String id;
    private String title;
    private BigDecimal price;
}
