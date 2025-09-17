package com.shreyashproject.GarageJobsSystem.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyashproject.GarageJobsSystem.entities.ServiceJob;
import com.shreyashproject.GarageJobsSystem.entities.Vehicle;
//import com.shreyashproject.GarageJobsSystem.models.ServiceJob;
import com.shreyashproject.GarageJobsSystem.repository.ServiceRepository;
import com.shreyashproject.GarageJobsSystem.repository.VehicleRepository;

@Service
public class ServiceJobService {

    @Autowired
    private ServiceRepository serviceRepo;
    @Autowired
    private VehicleRepository vehicleRepo;
    
    public List<ServiceJob> getAllJobs() {
        return serviceRepo.findAll();
    }

    public ServiceJob saveJob(ServiceJob job) {
    	job.setStatus(ServiceJob.Status.Pending); // ✅ safest and cleanest
    	return serviceRepo.save(job);
    }

    public Optional<ServiceJob> getJobById(Long id) {
        return serviceRepo.findById(id);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepo.findAll();
    }
    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepo.findById(id);
    }
    public void markJobCompleted(Long jobId) {
        ServiceJob job = serviceRepo.findById(jobId).orElseThrow();
        job.setStatus(ServiceJob.Status.Completed); // ✅ Correct enum value
        job.setServiceDate(LocalDate.now());
        job.getVehicle().setLastServiceDate(LocalDate.now());
        serviceRepo.save(job);
        vehicleRepo.save(job.getVehicle());
    }

}