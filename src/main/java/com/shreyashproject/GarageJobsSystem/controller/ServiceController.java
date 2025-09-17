package com.shreyashproject.GarageJobsSystem.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shreyashproject.GarageJobsSystem.entities.ServiceJob;
import com.shreyashproject.GarageJobsSystem.entities.Vehicle;
import com.shreyashproject.GarageJobsSystem.services.ServiceJobService;

@Controller
@RequestMapping("/service")
public class ServiceController {
	
	@Autowired
	private ServiceJobService serviceJobServ;
	
	@GetMapping
	public String listJobs(Model model) {
	    model.addAttribute("jobs", serviceJobServ.getAllJobs());
	    return "service/list"; // Ensure this matches your HTML filename
	}

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("serviceJob", new ServiceJob());
        model.addAttribute("vehicles", serviceJobServ.getAllVehicles());
        return "service/add";
    }

    @PostMapping("/save")
    public String saveJob(@ModelAttribute ServiceJob serviceJob, @RequestParam Long vehicleId) {
        // Fetch the Vehicle object using the vehicleId from the form
        Vehicle vehicle = serviceJobServ.getVehicleById(vehicleId)
            .orElseThrow(() -> new IllegalArgumentException("Invalid vehicle ID: " + vehicleId));

        // Set the vehicle on the service job
        serviceJob.setVehicle(vehicle);

        // ✅ Set the default status to PENDING using the enum
        serviceJob.setStatus(ServiceJob.Status.Pending);

        // Save the job
        serviceJobServ.saveJob(serviceJob);

        // Redirect to the job list page
        return "redirect:/service";
    }

    @GetMapping("/complete/{id}")
    public String completeJob(@PathVariable Long id) {
    	serviceJobServ.markJobCompleted(id);
        return "redirect:/service";
    }

}