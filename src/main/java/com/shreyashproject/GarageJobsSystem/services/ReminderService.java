package com.shreyashproject.GarageJobsSystem.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shreyashproject.GarageJobsSystem.entities.Vehicle;
import com.shreyashproject.GarageJobsSystem.repository.VehicleRepository;

@Service
public class ReminderService {

    @Autowired
    private VehicleRepository vehicleRepo;

    public List<Vehicle> getUpcomingReminders() {
        LocalDate cutoff = LocalDate.now().minusMonths(3);
        return vehicleRepo.findAll().stream().filter(v -> v.getLastServiceDate() != null && v.getLastServiceDate().isBefore(cutoff)).toList();
    }
}