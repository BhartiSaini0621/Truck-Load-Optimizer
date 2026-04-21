package com.smartload.optimizer.controller;

import com.smartload.optimizer.dto.OptimizeRequest;
import com.smartload.optimizer.dto.OptimizeResponse;
import com.smartload.optimizer.service.LoadOptimizerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/load-optimizer")
public class LoadOptimizerController {

    private final LoadOptimizerService service;

    public LoadOptimizerController(LoadOptimizerService service) {
        this.service = service;
    }

    @PostMapping("/optimize")
    public ResponseEntity<?> optimize(@RequestBody OptimizeRequest request) {

        if (request == null || request.getTruck() == null || request.getOrders() == null) {
            return ResponseEntity.badRequest().body("Invalid input");
        }

        if (request.getOrders().size() > 25) {
            return ResponseEntity.status(413).body("Too many orders");
        }

        OptimizeResponse response = service.optimize(request);

        return ResponseEntity.ok(response);
    }
}
