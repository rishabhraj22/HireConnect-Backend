package com.hireconnect.websitecontroller.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "application-service", url = "http://localhost:8084")
public interface ApplicationClient {

    @PostMapping("/applications/apply")
    Object apply(@RequestBody Object application);

    @GetMapping("/applications/candidate/{candidateId}")
    Object getByCandidate(@PathVariable Long candidateId);

    @GetMapping("/applications/job/{jobId}")
    Object getByJob(@PathVariable Long jobId);

    @PutMapping("/applications/status/{applicationId}")
    Object updateStatus(@PathVariable Long applicationId,
                        @RequestParam String status);

    @DeleteMapping("/applications/withdraw/{applicationId}")
    String withdraw(@PathVariable Long applicationId);

    @GetMapping("/applications/{applicationId}")
    Object getById(@PathVariable Long applicationId);

    @GetMapping("/applications/count/{jobId}")
    long countByJob(@PathVariable Long jobId);
    
    @GetMapping("/applications/user/{userId}")
    List<Object> getApplicationsByUser(@PathVariable Long userId);
}