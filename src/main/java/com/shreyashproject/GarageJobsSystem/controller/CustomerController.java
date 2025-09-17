package com.shreyashproject.GarageJobsSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.shreyashproject.GarageJobsSystem.entities.Customer;
import com.shreyashproject.GarageJobsSystem.services.CustomerService;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerServ;

    // Show list of customers
    @GetMapping("/list")
    public String Customerslist(Model model) {
        model.addAttribute("customer", customerServ.getAll());
        return "customer/list";
    }

    // Show add customer form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer/add";
    }

    // Save customer from form
    @PostMapping("/save")
    public String saveCustomer(@ModelAttribute("customer") Customer customer) {
        customerServ.save(customer);
        return "redirect:/customer/list"; // ✅ fixed redirect path
    }

    // Delete customer by ID
    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerServ.delete(id);
        return "redirect:/customer/list"; // ✅ fixed redirect path
    }
}