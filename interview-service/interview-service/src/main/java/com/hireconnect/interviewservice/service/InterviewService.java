package com.hireconnect.interviewservice.service;

import java.util.List;

import com.hireconnect.interviewservice.entity.Interview;

public interface InterviewService {

    Interview scheduleInterview(Interview interview);

    List<Interview> getAllInterviews();

    Interview getInterviewById(Long id);

    List<Interview> getInterviewsByCandidateId(Long candidateId);

    List<Interview> getInterviewsByCompanyName(String companyName);

    List<Interview> getInterviewsByStatus(String status);

    Interview updateInterview(Long id, Interview interview);

    void deleteInterview(Long id);
}