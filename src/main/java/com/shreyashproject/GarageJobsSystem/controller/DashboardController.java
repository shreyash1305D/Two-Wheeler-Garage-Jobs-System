package com.shreyashproject.GarageJobsSystem.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.shreyashproject.GarageJobsSystem.services.ReminderService;

@Controller
public class DashboardController {

    @Autowired
    private ReminderService reminderServ;

    @GetMapping("/dashboard")
    public String viewDashboard(Model m) {
        System.out.println("Dashboard accessed");
        m.addAttribute("upcomingServices", reminderServ.getUpcomingReminders());
        return "dashboard";
    }
}
