package com.hireconnect.analyticsservice.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.analyticsservice.dto.AnalyticsSummary;
import com.hireconnect.analyticsservice.service.AnalyticsService;

@RestController
@RequestMapping("/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/recruiter/{id}")
    public AnalyticsSummary recruiterStats(@PathVariable Long id) {
        return analyticsService.getPipelineStats(id);
    }

    @GetMapping("/admin")
    public AnalyticsSummary adminStats() {
        return analyticsService.getPlatformStats();
    }

    @GetMapping("/views/{id}")
    public int jobViews(@PathVariable Long id) {
        return analyticsService.getJobViewCount(id);
    }

    @GetMapping("/applications/{id}")
    public int applications(@PathVariable Long id) {
        return analyticsService.getAppCountByJob(id);
    }

    @GetMapping("/ratio/{id}")
    public double ratio(@PathVariable Long id) {
        return analyticsService.getViewToApplyRatio(id);
    }

    @GetMapping("/time-to-hire/{id}")
    public double timeToHire(@PathVariable Long id) {
        return analyticsService.getTimeToHire(id);
    }

    @GetMapping("/categories")
    public Map<String, Long> categories() {
        return analyticsService.getTopJobCategories();
    }
}