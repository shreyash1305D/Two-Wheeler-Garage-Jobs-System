package com.shreyashproject.GarageJobsSystem.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyashproject.GarageJobsSystem.entities.Customer;
import com.shreyashproject.GarageJobsSystem.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepo;
	
	public Customer save(Customer customer) {
		return customerRepo.save(customer);
	}
    public List<Customer> getAll() {
        return customerRepo.findAll();
    }

    public Customer getById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        customerRepo.deleteById(id);
    }

}
