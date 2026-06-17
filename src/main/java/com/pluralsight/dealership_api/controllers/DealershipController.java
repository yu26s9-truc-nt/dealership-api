package com.pluralsight.dealership_api.controllers;

import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.service.DealershipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {

    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping
    public ResponseEntity<List<Dealership>> getAllDealerships() {
        return ResponseEntity.ok(dealershipService.getAllDealerships());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dealership> getArtistById(@PathVariable Long id) {
        return dealershipService.getDealershipById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Dealership> createDealership(@RequestBody Dealership dealership) {
        Dealership created = dealershipService.createDealership(dealership);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dealership> updateDealership(@PathVariable Long id, @RequestBody Dealership dealership) {
        return dealershipService.updateDealership(id, dealership)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDealership(@PathVariable Long id) {
        if (dealershipService.deleteDealership(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
