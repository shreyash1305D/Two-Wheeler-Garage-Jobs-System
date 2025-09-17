package com.shreyashproject.GarageJobsSystem.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyashproject.GarageJobsSystem.entities.ServiceJob;
import com.shreyashproject.GarageJobsSystem.entities.SpareParts;
import com.shreyashproject.GarageJobsSystem.repository.ServiceRepository;
import com.shreyashproject.GarageJobsSystem.repository.SparePartsRepository;

@Service
public class SparePartsService {
	@Autowired
	private SparePartsRepository sparePartsRepo;
    @Autowired 
    private ServiceRepository serviceRepo;

    public List<SpareParts> getPartsByServiceId(Long serviceId) {
        return sparePartsRepo.findByServiceServiceId(serviceId);
    }

    public SpareParts savePart(SpareParts part) {
        return sparePartsRepo.save(part);
    }
    public List<ServiceJob> getAllJobs() {
        return serviceRepo.findAll();
    }

}
