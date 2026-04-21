package com.smartload.optimizer.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class Truck {

    private String id;
    private long maxWeightLbs;
    private long maxVolumeCuft;
}
