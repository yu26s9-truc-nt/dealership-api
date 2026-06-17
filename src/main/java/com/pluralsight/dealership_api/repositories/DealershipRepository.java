package com.pluralsight.dealership_api.repositories;

import com.pluralsight.dealership_api.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealershipRepository extends JpaRepository<Dealership, Long> {
}