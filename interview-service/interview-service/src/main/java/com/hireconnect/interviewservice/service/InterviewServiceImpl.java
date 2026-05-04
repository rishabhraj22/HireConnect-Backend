package com.hireconnect.interviewservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireconnect.interviewservice.entity.Interview;
import com.hireconnect.interviewservice.repository.InterviewRepository;

@Service
public class InterviewServiceImpl implements InterviewService {

    @Autowired
    private InterviewRepository repository;

    @Override
    public Interview scheduleInterview(Interview interview) {
        return repository.save(interview);
    }

    @Override
    public List<Interview> getAllInterviews() {
        return repository.findAll();
    }

    @Override
    public Interview getInterviewById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Interview> getInterviewsByCandidateId(Long candidateId) {
        return repository.findByCandidateId(candidateId);
    }

    @Override
    public List<Interview> getInterviewsByCompanyName(String companyName) {
        return repository.findByCompanyName(companyName);
    }

    @Override
    public List<Interview> getInterviewsByStatus(String status) {
        return repository.findByStatus(status);
    }

    @Override
    public Interview updateInterview(Long id, Interview interview) {

        Interview existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setCandidateName(interview.getCandidateName());
            existing.setCompanyName(interview.getCompanyName());
            existing.setInterviewType(interview.getInterviewType());
            existing.setMode(interview.getMode());
            existing.setLocation(interview.getLocation());
            existing.setMeetingLink(interview.getMeetingLink());
            existing.setScheduledDateTime(interview.getScheduledDateTime());
            existing.setStatus(interview.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteInterview(Long id) {
        repository.deleteById(id);
    }
}