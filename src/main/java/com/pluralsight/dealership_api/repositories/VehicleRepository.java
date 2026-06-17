package com.pluralsight.dealership_api.repositories;

import com.pluralsight.dealership_api.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByDealershipId(Long dealershipId);
}