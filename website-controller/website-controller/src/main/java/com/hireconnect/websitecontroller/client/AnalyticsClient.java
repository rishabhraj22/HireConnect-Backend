package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "analytics-service", url = "http://localhost:8088")
public interface AnalyticsClient {

    @GetMapping("/analytics/recruiter/{id}")
    Object recruiterStats(@PathVariable Long id);

    @GetMapping("/analytics/admin")
    Object adminStats();

    @GetMapping("/analytics/views/{id}")
    Object jobViews(@PathVariable Long id);

    @GetMapping("/analytics/applications/{id}")
    Object applications(@PathVariable Long id);

    @GetMapping("/analytics/ratio/{id}")
    Object ratio(@PathVariable Long id);

    @GetMapping("/analytics/time-to-hire/{id}")
    Object timeToHire(@PathVariable Long id);

    @GetMapping("/analytics/categories")
    Object categories();
}