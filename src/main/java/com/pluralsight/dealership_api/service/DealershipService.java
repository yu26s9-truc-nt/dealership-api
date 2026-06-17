package com.pluralsight.dealership_api.service;

import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.DealershipRepository;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DealershipService {
    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }

    public List<Dealership> getAllDealerships() {
        return dealershipRepository.findAll();
    }

    public Optional<Dealership> getDealershipById(Long id) {
        return dealershipRepository.findById(id);
    }

    public Dealership createDealership(Dealership dealership) {
        return dealershipRepository.save(dealership);
    }

    public Optional<Dealership> updateDealership(Long id, Dealership updatedDealership) {
        return dealershipRepository.findById(id).map(existing -> {
            existing.setName(updatedDealership.getName());
            existing.setAddress(updatedDealership.getAddress());
            existing.setPhone(updatedDealership.getPhone());
            return dealershipRepository.save(existing);
        });
    }

    public boolean deleteDealership(Long id) {
        if (dealershipRepository.existsById(id)) {
            dealershipRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
