package com.smartload.optimizer.dto;

import java.util.List;
import com.smartload.optimizer.entities.Truck;
import com.smartload.optimizer.entities.Order;
import lombok.Data;

@Data
public class OptimizeRequest {
    private Truck truck;
    private List<Order> orders;

}
