package com.hireconnect.applicationservice.service;

import java.util.List;

import com.hireconnect.applicationservice.entity.Application;

public interface ApplicationService {

    Application submitApplication(Application application);

    List<Application> getByCandidate(Long candidateId);

    List<Application> getByJob(Long jobId);

    Application updateStatus(Long applicationId, String status);

    void withdrawApplication(Long applicationId);

    Application getById(Long applicationId);

    long countByJob(Long jobId);
}