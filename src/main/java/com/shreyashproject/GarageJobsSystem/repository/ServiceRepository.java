package com.shreyashproject.GarageJobsSystem.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shreyashproject.GarageJobsSystem.entities.ServiceJob;


public interface ServiceRepository extends JpaRepository<ServiceJob, Long>{
	List<ServiceJob> findByVehicleVehicleId(Long vehicleId);
	List<ServiceJob> findByStatus(ServiceJob.Status Status);
	

}
