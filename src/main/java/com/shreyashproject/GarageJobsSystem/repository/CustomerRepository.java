package com.shreyashproject.GarageJobsSystem.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.shreyashproject.GarageJobsSystem.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	Customer findByEmail(String email);
}
