package com.shreyashproject.GarageJobsSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.shreyashproject.GarageJobsSystem.entities.ServiceJob;
import com.shreyashproject.GarageJobsSystem.entities.SpareParts;
import com.shreyashproject.GarageJobsSystem.repository.ServiceRepository;
import com.shreyashproject.GarageJobsSystem.repository.SparePartsRepository;
import com.shreyashproject.GarageJobsSystem.services.SparePartsService;

@Controller
@RequestMapping("/parts")
public class SparePartsController {

    @Autowired 
    private SparePartsService sparePartsServ;

    @Autowired
    private ServiceRepository serviceRepo;

    @Autowired
    private SparePartsRepository sparePartsRepo;

    // ✅ Show form to add a spare part
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("part", new SpareParts());
        model.addAttribute("jobs", sparePartsServ.getAllJobs());
        return "parts/add";
    }

    // ✅ Save spare part with linked service job
    @PostMapping("/save")
    public String savePart(@ModelAttribute SpareParts part, @RequestParam Long serviceId) {
        ServiceJob job = serviceRepo.findById(serviceId).orElseThrow();
        part.setService(job);
        sparePartsServ.savePart(part);
        return "redirect:/service";
    }

    // ✅ Redirect /parts to /parts/list
    @GetMapping
    public String redirectToList() {
        return "redirect:/parts/list";
    }

    // ✅ Show list of all spare parts
    @GetMapping("/list")
    public String showPartsList(Model model) {
        model.addAttribute("parts", sparePartsRepo.findAll());
        return "parts/list";
    }
}