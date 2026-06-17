package com.pluralsight.dealership_api.service;

import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.DealershipRepository;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final DealershipRepository dealershipRepository;

    public VehicleService(VehicleRepository vehicleRepository, DealershipRepository dealershipRepository) {
        this.vehicleRepository = vehicleRepository;
        this.dealershipRepository = dealershipRepository;
    }

    public List<Vehicle> getVehicleByDealership(Long dealershipId) {
        return vehicleRepository.findByDealershipId(dealershipId);
    }

    public Vehicle createVehicle(Vehicle vehicle) {
        Dealership dealership = dealershipRepository.findById(vehicle.getDealership().getId())
                .orElseThrow(() -> new RuntimeException("Dealership not found"));

        vehicle.setDealership(dealership);
        return vehicleRepository.save(vehicle);
    }
}
