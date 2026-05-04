package com.hireconnect.websitecontroller.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hireconnect.websitecontroller.client.ApplicationClient;
import com.hireconnect.websitecontroller.client.InterviewClient;
import com.hireconnect.websitecontroller.client.JobClient;
import com.hireconnect.websitecontroller.client.NotificationClient;
import com.hireconnect.websitecontroller.client.ProfileClient;

@RestController
@RequestMapping("/candidate")
@CrossOrigin("*")
public class CandidateController {

    @Autowired
    private ProfileClient profileClient;

    @Autowired
    private JobClient jobClient;

    @Autowired
    private NotificationClient notificationClient;

    @Autowired
    private ApplicationClient applicationClient;
    
    @Autowired
    private InterviewClient interviewClient;

    @GetMapping("/home")
    public String home() {
        return "Welcome Candidate Dashboard";
    }

    @GetMapping("/profile")
    public String viewProfile() {
        return "Candidate Profile Page";
    }

    @GetMapping("/jobs")
    public Object searchJobs() {
        return jobClient.getAllJobs();
    }

    @GetMapping("/job/{id}")
    public Object getJob(@PathVariable Long id) {
        return jobClient.getJobById(id);
    }

    @PostMapping("/apply")
    public Object applyForJob(@RequestBody Object application) {
        try {
            return applicationClient.apply(application);
        } catch (feign.FeignException e) {
            int status = e.status();
            String content = null;
            try {
                content = e.contentUTF8();
            } catch (Exception ex) {
                content = null;
            }
            
            // Return the content directly; if it's JSON, Spring will handle it
            // Otherwise wrap in error response
            if (content != null && !content.isEmpty()) {
                return ResponseEntity.status(status)
                        .header("Content-Type", "application/json")
                        .body(content);
            }
            
            // Fallback error response
            Map<String, Object> err = new HashMap<>();
            err.put("message", "Error: HTTP " + status);
            return ResponseEntity.status(status).body(err);
        } catch (Exception e) {
            Map<String, Object> err = new HashMap<>();
            err.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

    @GetMapping("/applications/{candidateId}")
    public Object viewApplications(@PathVariable Long candidateId) {
        return applicationClient.getByCandidate(candidateId);
    }

    @DeleteMapping("/application/withdraw/{applicationId}")
    public String withdraw(@PathVariable Long applicationId) {
        return applicationClient.withdraw(applicationId);
    }

    @GetMapping("/notifications")
    public String notifications() {
        return "Your Notifications";
    }
    
    @GetMapping("/dashboard/{userId}")
    public Object getDashboard(@PathVariable Long userId) {

        Map<String, Object> data = new HashMap<>();

        int applications = applicationClient.getApplicationsByUser(userId) != null
                ? applicationClient.getApplicationsByUser(userId).size() : 0;

        int savedJobs = jobClient.getSavedJobs(userId) != null
                ? jobClient.getSavedJobs(userId).size() : 0;

        int interviews = interviewClient.getUserInterviews(userId) != null
                ? interviewClient.getUserInterviews(userId).size() : 0;

        data.put("applications", applications);
        data.put("savedJobs", savedJobs);
        data.put("interviews", interviews);
        data.put("profileStrength", 90);

        return data;
    }
}