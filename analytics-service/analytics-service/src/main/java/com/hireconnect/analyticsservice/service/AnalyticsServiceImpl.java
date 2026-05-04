package com.hireconnect.analyticsservice.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.hireconnect.analyticsservice.dto.AnalyticsSummary;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Override
    public int getJobViewCount(Long recruiterId) {
        return 540;
    }

    @Override
    public int getAppCountByJob(Long recruiterId) {
        return 150;
    }

    @Override
    public double getViewToApplyRatio(Long recruiterId) {
        int views = getJobViewCount(recruiterId);
        int apps = getAppCountByJob(recruiterId);

        if (apps == 0) {
            return 0.0;
        }

        return (double) views / apps;
    }

    @Override
    public double getTimeToHire(Long recruiterId) {
        return 8.5;
    }

    @Override
    public AnalyticsSummary getPipelineStats(Long recruiterId) {

        return new AnalyticsSummary(
                12,
                150,
                40,
                10,
                30,
                getTimeToHire(recruiterId),
                getViewToApplyRatio(recruiterId)
        );
    }

    @Override
    public AnalyticsSummary getPlatformStats() {

        return new AnalyticsSummary(
                520,
                6300,
                1200,
                420,
                800,
                10.2,
                4.7
        );
    }

    @Override
    public Map<String, Long> getTopJobCategories() {

        Map<String, Long> categories = new LinkedHashMap<>();

        categories.put("Software Development", 180L);
        categories.put("Data Science", 120L);
        categories.put("Cloud Engineering", 95L);
        categories.put("Cyber Security", 70L);
        categories.put("UI UX Design", 55L);

        return categories;
    }
}