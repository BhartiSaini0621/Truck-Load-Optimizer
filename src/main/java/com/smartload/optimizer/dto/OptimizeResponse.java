package com.smartload.optimizer.dto;

import lombok.Data;

import java.util.List;

@Data
public class OptimizeResponse {
    private String truckId;
    private List<String> selectedOrderIds;
    private long totalPayoutCents;
    private long totalWeightLbs;
    private long totalVolumeCuft;
    private double utilizationWeightPercent;
    private double utilizationVolumePercent;
}
