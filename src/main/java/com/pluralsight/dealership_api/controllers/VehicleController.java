package com.pluralsight.dealership_api.controllers;

import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/dealership/{dealershipId}")
    public ResponseEntity<List<Vehicle>> getVehiclesByDealership(@PathVariable Long dealershipId) {
        return ResponseEntity.ok(vehicleService.getVehicleByDealership(dealershipId));
    }

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@Valid @RequestBody Vehicle vehicle) {
        Vehicle created = vehicleService.createVehicle(vehicle);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}