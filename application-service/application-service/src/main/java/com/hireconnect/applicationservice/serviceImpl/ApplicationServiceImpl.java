package com.hireconnect.applicationservice.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireconnect.applicationservice.entity.Application;
import com.hireconnect.applicationservice.repository.ApplicationRepository;
import com.hireconnect.applicationservice.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository repository;

    @Override
    public Application submitApplication(Application application) {

        repository.findByJobIdAndCandidateId(
                application.getJobId(),
                application.getCandidateId()
        ).ifPresent(a -> {
            throw new RuntimeException("Already applied for this job");
        });

        application.setAppliedAt(LocalDate.now());
        application.setStatus("Applied");

        return repository.save(application);
    }

    @Override
    public List<Application> getByCandidate(Long candidateId) {
        return repository.findByCandidateId(candidateId);
    }

    @Override
    public List<Application> getByJob(Long jobId) {
        return repository.findByJobId(jobId);
    }

    @Override
    public Application updateStatus(Long applicationId, String status) {
        Application app = repository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);
        return repository.save(app);
    }

    @Override
    public void withdrawApplication(Long applicationId) {
        repository.deleteById(applicationId);
    }

    @Override
    public Application getById(Long applicationId) {
        return repository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
    }

    @Override
    public long countByJob(Long jobId) {
        return repository.countByJobId(jobId);
    }
}