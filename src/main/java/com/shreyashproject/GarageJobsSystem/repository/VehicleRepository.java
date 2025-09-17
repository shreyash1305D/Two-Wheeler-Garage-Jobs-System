package com.shreyashproject.GarageJobsSystem.repository;


import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.shreyashproject.GarageJobsSystem.entities.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>{
	List<Vehicle> findByCustomerCustomerId(Long customerId);
	List<Vehicle> findByLastServiceDateBefore(LocalDate date);

}
