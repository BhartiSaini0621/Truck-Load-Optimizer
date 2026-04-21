package com.smartload.optimizer.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
public class Order {
    private String id;
    private long payoutCents;
    private long weightLbs;
    private long volumeCuft;
    private String origin;
    private String destination;
    private LocalDate pickupDate;
    private LocalDate deliveryDate;
    @JsonProperty("isHazmat")
    private boolean isHazmat;

}