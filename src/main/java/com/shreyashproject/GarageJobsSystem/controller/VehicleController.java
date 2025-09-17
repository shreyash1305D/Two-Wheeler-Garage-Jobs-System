package com.shreyashproject.GarageJobsSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.shreyashproject.GarageJobsSystem.entities.Customer;
import com.shreyashproject.GarageJobsSystem.entities.Vehicle;
import com.shreyashproject.GarageJobsSystem.services.CustomerService;
import com.shreyashproject.GarageJobsSystem.services.VehicleService;

@Controller
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleServ;

    @Autowired
    private CustomerService customerServ;

    @GetMapping
    public String listVehicles(Model model) {
        model.addAttribute("vehicle", vehicleServ.getAllVehicles());
        return "vehicle/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("customer", customerServ.getAll()); // ✅ matches HTML
        return "vehicle/add";
    }

    @PostMapping("/save")
    public String saveVehicle(@RequestParam Long customerId,
                              @ModelAttribute Vehicle vehicle) {
        Customer customer = customerServ.getById(customerId);
        vehicle.setCustomer(customer);
        vehicleServ.saveVehicle(vehicle);
        return "redirect:/vehicle";
    }

    @GetMapping("/delete/{id}")
    public String deleteVehicle(@PathVariable Long id) {
        vehicleServ.deleteVehicle(id);
        return "redirect:/vehicle";
    }

    @GetMapping("/due")
    public String dueVehicles(Model model) {
        model.addAttribute("dueVehicles", vehicleServ.getDueForService());
        return "due_vehicles";
    }
}