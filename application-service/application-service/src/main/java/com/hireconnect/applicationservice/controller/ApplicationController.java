package com.hireconnect.applicationservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hireconnect.applicationservice.entity.Application;
import com.hireconnect.applicationservice.service.ApplicationService;

@RestController
@RequestMapping("/applications")
@CrossOrigin("*")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody Application application) {
        try {
            Application saved = service.submitApplication(application);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(java.util.Map.of("message", ex.getMessage()));
        }
    }

    @GetMapping({"/candidate/{candidateId}", "/user/{userId}"})
    public List<Application> getByUser(@PathVariable(required = false) Long candidateId, @PathVariable(required = false) Long userId) {

        Long id = (candidateId != null) ? candidateId : userId;
        return service.getByCandidate(id);
    }

    @GetMapping("/job/{jobId}")
    public List<Application> getByJob(@PathVariable Long jobId) {
        return service.getByJob(jobId);
    }

    @PutMapping("/status/{applicationId}")
    public Application updateStatus(@PathVariable Long applicationId,
                                    @RequestParam String status) {
        return service.updateStatus(applicationId, status);
    }

    @DeleteMapping("/withdraw/{applicationId}")
    public String withdraw(@PathVariable Long applicationId) {
        service.withdrawApplication(applicationId);
        return "Application withdrawn successfully";
    }

    @GetMapping("/{applicationId}")
    public Application getById(@PathVariable Long applicationId) {
        return service.getById(applicationId);
    }

    @GetMapping("/count/{jobId}")
    public long countByJob(@PathVariable Long jobId) {
        return service.countByJob(jobId);
    }
}