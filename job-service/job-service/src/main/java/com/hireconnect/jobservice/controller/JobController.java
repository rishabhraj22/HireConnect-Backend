package com.hireconnect.jobservice.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.jobservice.entity.Job;
import com.hireconnect.jobservice.service.JobService;

@RestController
@RequestMapping("/jobs")
@CrossOrigin("*")
public class JobController {

    @Autowired
    private JobService service;
    private Map<Long, List<Job>> savedJobsMap = new HashMap<>();

    @PostMapping("/add")
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return service.getJobById(id);
    }

    @PutMapping("/update/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return service.updateJob(id, job);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
        return "Job Deleted Successfully";
    }

    @GetMapping("/title/{title}")
    public List<Job> searchByTitle(@PathVariable String title) {
        return service.searchByTitle(title);
    }

    @GetMapping("/category/{category}")
    public List<Job> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/location/{location}")
    public List<Job> getByLocation(@PathVariable String location) {
        return service.getByLocation(location);
    }

    @GetMapping("/status/{status}")
    public List<Job> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }
    
    @GetMapping("/postedBy/{id}")
    public List<Job> getByPostedBy(@PathVariable Long id) {
        return service.getByPostedBy(id);
    }
    
    @PostMapping("/save/{userId}/{jobId}")
    public String saveJob(@PathVariable Long userId, @PathVariable Long jobId) {

        Job job = service.getJobById(jobId);

        savedJobsMap.putIfAbsent(userId, new ArrayList<>());
        savedJobsMap.get(userId).add(job);

        return "Job saved successfully";
    }
    
    @GetMapping("/saved/{userId}")
    public List<Job> getSavedJobs(@PathVariable Long userId) {
        return savedJobsMap.getOrDefault(userId, new ArrayList<>());
    }
}