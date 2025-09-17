package com.shreyashproject.GarageJobsSystem.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyashproject.GarageJobsSystem.entities.Customer;
import com.shreyashproject.GarageJobsSystem.entities.Vehicle;
import com.shreyashproject.GarageJobsSystem.repository.CustomerRepository;
import com.shreyashproject.GarageJobsSystem.repository.VehicleRepository;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepo;
    @Autowired
	private CustomerRepository customerRepo;

    public List<Vehicle> getAllVehicles() {
        return vehicleRepo.findAll();
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepo.save(vehicle);
    }

    public  Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepo.findById(id);
    }

    public void deleteVehicle(Long id) {
        vehicleRepo.deleteById(id);
    }


    public List<Vehicle> getDueForService(){
    	LocalDate cutoff = LocalDate.now().minusMonths(3);
    	return vehicleRepo.findAll().stream().filter(v -> v.getLastServiceDate() != null && v.getLastServiceDate().isBefore(cutoff)).toList();
        
    }
    
    public Vehicle updateServiceDate(Long vehicleId, LocalDate newDate) {
    	Vehicle vehicle = vehicleRepo.findById(vehicleId).orElse(null);
    	if(vehicle != null) {
    		vehicle.setLastServiceDate(newDate);
    		return vehicleRepo.save(vehicle);
    	}
    	return null;
    }
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

}