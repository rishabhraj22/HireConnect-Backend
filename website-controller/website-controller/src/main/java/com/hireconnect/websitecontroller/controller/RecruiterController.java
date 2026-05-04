package com.hireconnect.websitecontroller.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hireconnect.websitecontroller.client.SubscriptionClient;
import com.hireconnect.websitecontroller.client.AnalyticsClient;

import com.hireconnect.websitecontroller.client.ApplicationClient;
import com.hireconnect.websitecontroller.client.JobClient;

@RestController
@RequestMapping("/recruiter")
@CrossOrigin("*")
public class RecruiterController {

    @Autowired
    private JobClient jobClient;

    @Autowired
    private ApplicationClient applicationClient;
    
    @Autowired
    private SubscriptionClient subscriptionClient;
    
    @Autowired
    private AnalyticsClient analyticsClient;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Recruiter Dashboard";
    }

    @PostMapping("/job/post")
    public Object postJob(@RequestBody Object job) {
        return jobClient.addJob(job);
    }

    @PutMapping("/job/edit/{jobId}")
    public Object editJob(@PathVariable Long jobId,
                          @RequestBody Object job) {
        return jobClient.updateJob(jobId, job);
    }

    @DeleteMapping("/job/delete/{jobId}")
    public String deleteJob(@PathVariable Long jobId) {
        return jobClient.deleteJob(jobId);
    }

    @GetMapping("/jobs/{recruiterId}")
    public Object myJobs(@PathVariable Long recruiterId) {
        return jobClient.getByPostedBy(recruiterId);
    }

    @GetMapping("/applications/{jobId}")
    public Object viewApplications(@PathVariable Long jobId) {
        return applicationClient.getByJob(jobId);
    }

    @PutMapping("/shortlist/{applicationId}")
    public Object shortlist(@PathVariable Long applicationId) {
        return applicationClient.updateStatus(applicationId, "SHORTLISTED");
    }

    @PutMapping("/reject/{applicationId}")
    public Object reject(@PathVariable Long applicationId) {
        return applicationClient.updateStatus(applicationId, "REJECTED");
    }
    
    @GetMapping("/plan/{recruiterId}")
    public Object managePlan(@PathVariable Integer recruiterId) {
        return subscriptionClient.getByRecruiter(recruiterId);
    }

    @PostMapping("/plan/subscribe")
    public Object subscribe(@RequestParam Integer recruiterId,
                            @RequestParam String plan) {
        return subscriptionClient.subscribe(recruiterId, plan);
    }

    @GetMapping("/invoices/{recruiterId}")
    public Object viewInvoices(@PathVariable Integer recruiterId) {
        return subscriptionClient.getInvoices(recruiterId);
    }
    
    @GetMapping("/analytics/{recruiterId}")
    public Object analytics(@PathVariable Long recruiterId) {
        return analyticsClient.recruiterStats(recruiterId);
    }
}