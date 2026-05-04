package com.hireconnect.websitecontroller.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "job-service", url = "http://localhost:8083")
public interface JobClient {

    // Candidate APIs
    @GetMapping("/jobs/all")
    List<Object> getAllJobs();

    @GetMapping("/jobs/{id}")
    Object getJobById(@PathVariable Long id);

    @GetMapping("/jobs/title/{title}")
    List<Object> searchByTitle(@PathVariable String title);

    @GetMapping("/jobs/location/{location}")
    List<Object> getByLocation(@PathVariable String location);

    @GetMapping("/jobs/category/{category}")
    List<Object> getByCategory(@PathVariable String category);

    // Recruiter APIs
    @PostMapping("/jobs/add")
    Object addJob(@RequestBody Object job);

    @PutMapping("/jobs/update/{id}")
    Object updateJob(@PathVariable Long id, @RequestBody Object job);

    @DeleteMapping("/jobs/delete/{id}")
    String deleteJob(@PathVariable Long id);

    @GetMapping("/jobs/postedBy/{id}")
    Object getByPostedBy(@PathVariable Long id);
    
    @GetMapping("/jobs/saved/{userId}")
    List<Object> getSavedJobs(@PathVariable Long userId);
}