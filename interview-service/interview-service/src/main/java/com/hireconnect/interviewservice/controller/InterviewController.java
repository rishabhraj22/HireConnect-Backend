package com.hireconnect.interviewservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.interviewservice.entity.Interview;
import com.hireconnect.interviewservice.service.InterviewService;

@RestController
@RequestMapping("/interviews")
@CrossOrigin(origins = "*")
public class InterviewController {

    @Autowired
    private InterviewService service;

    @PostMapping
    public Interview scheduleInterview(@RequestBody Interview interview) {
        return service.scheduleInterview(interview);
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return service.getAllInterviews();
    }

    @GetMapping("/{id}")
    public Interview getInterviewById(@PathVariable Long id) {
        return service.getInterviewById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Interview> getByUser(@PathVariable Long userId) {
        return service.getInterviewsByCandidateId(userId);
    }

    @GetMapping("/company/{companyName}")
    public List<Interview> getByCompany(@PathVariable String companyName) {
        return service.getInterviewsByCompanyName(companyName);
    }

    @GetMapping("/status/{status}")
    public List<Interview> getByStatus(@PathVariable String status) {
        return service.getInterviewsByStatus(status);
    }

    @PutMapping("/{id}")
    public Interview updateInterview(@PathVariable Long id,
                                     @RequestBody Interview interview) {
        return service.updateInterview(id, interview);
    }

    @DeleteMapping("/{id}")
    public String deleteInterview(@PathVariable Long id) {
        service.deleteInterview(id);
        return "Interview deleted successfully";
    }
    
    @GetMapping({"/user/{userId}", "/candidate/{candidateId}"})
    public List<Interview> getByUser(
            @PathVariable(required = false) Long userId,
            @PathVariable(required = false) Long candidateId) {

        Long id = (userId != null) ? userId : candidateId;
        return service.getInterviewsByCandidateId(id);
    }
}