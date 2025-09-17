package com.shreyashproject.GarageJobsSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shreyashproject.GarageJobsSystem.entities.SpareParts;

public interface SparePartsRepository extends JpaRepository<SpareParts, Long> {
    List<SpareParts> findByServiceServiceId(Long serviceId);
}
