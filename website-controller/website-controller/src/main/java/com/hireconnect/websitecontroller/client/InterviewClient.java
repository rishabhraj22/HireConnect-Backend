package com.hireconnect.websitecontroller.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "INTERVIEW-SERVICE")
public interface InterviewClient {

    @GetMapping("/interviews/user/{userId}")
    List<Object> getUserInterviews(@PathVariable Long userId);
}