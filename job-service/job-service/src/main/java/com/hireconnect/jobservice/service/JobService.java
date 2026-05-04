package com.hireconnect.jobservice.service;

import java.util.List;
import com.hireconnect.jobservice.entity.Job;

public interface JobService {

    Job addJob(Job job);

    List<Job> getAllJobs();

    Job getJobById(Long id);

    Job updateJob(Long id, Job job);

    void deleteJob(Long id);

    List<Job> searchByTitle(String title);

    List<Job> getByCategory(String category);

    List<Job> getByLocation(String location);

    List<Job> getByStatus(String status);

    List<Job> getByPostedBy(Long postedBy);

    List<Job> searchJobs(String title, String location,
                         double salaryMin, double salaryMax);
}