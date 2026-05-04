package com.hireconnect.websitecontroller.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hireconnect.websitecontroller.client.AnalyticsClient;

import com.hireconnect.websitecontroller.client.JobClient;
import com.hireconnect.websitecontroller.client.SubscriptionClient;
import com.hireconnect.websitecontroller.client.UserClient;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private JobClient jobClient;

    @Autowired
    private SubscriptionClient subscriptionClient;
    
    @Autowired
    private AnalyticsClient analyticsClient;
    
    @Autowired
    private UserClient userClient;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Admin Dashboard";
    }

    @GetMapping("/users")
    public Object users() {
        return userClient.getAllUsers();
    }
    
    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userClient.deleteUser(id);
    }

    @GetMapping("/jobs")
    public Object jobs() {
        return jobClient.getAllJobs();
    }

    @DeleteMapping("/job/delete/{jobId}")
    public String deleteJob(@PathVariable Long jobId) {
        return jobClient.deleteJob(jobId);
    }

    @PutMapping("/suspend/{userId}")
    public String suspend(@PathVariable Long userId) {
        return "User Suspended : " + userId;
    }

    @GetMapping("/subscriptions/{recruiterId}")
    public Object subscriptions(@PathVariable Integer recruiterId) {
        return subscriptionClient.getByRecruiter(recruiterId);
    }

    @GetMapping("/invoices/{recruiterId}")
    public Object invoices(@PathVariable Integer recruiterId) {
        return subscriptionClient.getInvoices(recruiterId);
    }

    @GetMapping("/analytics")
    public Object analytics() {
        return analyticsClient.adminStats();
    }

    @GetMapping("/report/export")
    public Object exportReport() {
        return analyticsClient.categories();
    }
}