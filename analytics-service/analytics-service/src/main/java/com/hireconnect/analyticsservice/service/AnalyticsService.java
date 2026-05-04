package com.hireconnect.analyticsservice.service;

import java.util.Map;
import com.hireconnect.analyticsservice.dto.AnalyticsSummary;

public interface AnalyticsService {

    int getJobViewCount(Long recruiterId);

    int getAppCountByJob(Long recruiterId);

    double getViewToApplyRatio(Long recruiterId);

    double getTimeToHire(Long recruiterId);

    AnalyticsSummary getPipelineStats(Long recruiterId);

    AnalyticsSummary getPlatformStats();

    Map<String, Long> getTopJobCategories();
}