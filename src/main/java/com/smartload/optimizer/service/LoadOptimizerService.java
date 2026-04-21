package com.smartload.optimizer.service;

import com.smartload.optimizer.dto.OptimizeRequest;
import com.smartload.optimizer.dto.OptimizeResponse;
import com.smartload.optimizer.entities.Order;
import com.smartload.optimizer.entities.Truck;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoadOptimizerService {

    public OptimizeResponse optimize(OptimizeRequest request) {

        Truck truck = request.getTruck();
        List<Order> orders = request.getOrders();

        int n = orders.size();

        long bestPayout = 0;
        List<Order> bestSelection = new ArrayList<>();

        for (int mask = 0; mask < (1 << n); mask++) {

            long totalWeight = 0;
            long totalVolume = 0;
            long totalPayout = 0;

            List<Order> selected = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    Order o = orders.get(i);

                    totalWeight += o.getWeightLbs();
                    totalVolume += o.getVolumeCuft();
                    totalPayout += o.getPayoutCents();

                    selected.add(o);

                    if (totalWeight > truck.getMaxWeightLbs()) break;
                    if (totalVolume > truck.getMaxVolumeCuft()) break;
                }
            }

            if (totalWeight > truck.getMaxWeightLbs()) continue;
            if (totalVolume > truck.getMaxVolumeCuft()) continue;

            if (isValid(selected)) {
                if (totalPayout > bestPayout) {
                    bestPayout = totalPayout;
                    bestSelection = selected;
                }
            }
        }

        return buildResponse(truck, bestSelection);
    }

    private boolean isValid(List<Order> orders) {

        if (orders.isEmpty()) return false;

        String origin = orders.get(0).getOrigin();
        String destination = orders.get(0).getDestination();

        boolean hasHaz = false;
        boolean hasNonHaz = false;

        for (Order o : orders) {

            if (!o.getOrigin().equals(origin)) return false;
            if (!o.getDestination().equals(destination)) return false;

            if (o.getPickupDate().isAfter(o.getDeliveryDate())) return false;

            if (o.isHazmat()) hasHaz = true;
            else hasNonHaz = true;
        }

        if (hasHaz && hasNonHaz) return false;

        return true;
    }

    private OptimizeResponse buildResponse(Truck truck, List<Order> orders) {

        long totalWeight = 0;
        long totalVolume = 0;
        long totalPayout = 0;

        List<String> ids = new ArrayList<>();

        for (Order o : orders) {
            totalWeight += o.getWeightLbs();
            totalVolume += o.getVolumeCuft();
            totalPayout += o.getPayoutCents();
            ids.add(o.getId());
        }

        OptimizeResponse res = new OptimizeResponse();
        res.setTruckId(truck.getId());
        res.setSelectedOrderIds(ids);
        res.setTotalPayoutCents(totalPayout);
        res.setTotalWeightLbs(totalWeight);
        res.setTotalVolumeCuft(totalVolume);

        res.setUtilizationWeightPercent(
                (double) totalWeight / truck.getMaxWeightLbs() * 100
        );
        res.setUtilizationVolumePercent(
                (double) totalVolume / truck.getMaxVolumeCuft() * 100
        );

        return res;
    }
}