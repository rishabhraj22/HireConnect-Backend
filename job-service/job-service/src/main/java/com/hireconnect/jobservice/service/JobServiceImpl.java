package com.hireconnect.jobservice.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireconnect.jobservice.entity.Job;
import com.hireconnect.jobservice.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository repo;

    @Override
    public Job addJob(Job job) {
        if (job.getPostedAt() == null) {
            job.setPostedAt(LocalDate.now());
        }

        if (job.getStatus() == null || job.getStatus().isEmpty()) {
            job.setStatus("OPEN");
        }

        return repo.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Job updateJob(Long id, Job updatedJob) {
        Job existing = repo.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setTitle(updatedJob.getTitle());
        existing.setCategory(updatedJob.getCategory());
        existing.setType(updatedJob.getType());
        existing.setLocation(updatedJob.getLocation());
        existing.setSalaryMin(updatedJob.getSalaryMin());
        existing.setSalaryMax(updatedJob.getSalaryMax());
        existing.setDescription(updatedJob.getDescription());
        existing.setSkills(updatedJob.getSkills());
        existing.setExperienceRequired(updatedJob.getExperienceRequired());
        existing.setPostedBy(updatedJob.getPostedBy());
        existing.setStatus(updatedJob.getStatus());

        return repo.save(existing);
    }

    @Override
    public void deleteJob(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Job> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Job> getByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Job> getByLocation(String location) {
        return repo.findByLocationIgnoreCase(location);
    }

    @Override
    public List<Job> getByStatus(String status) {
        return repo.findByStatusIgnoreCase(status);
    }

    @Override
    public List<Job> getByPostedBy(Long postedBy) {
        return repo.findByPostedBy(postedBy);
    }

    @Override
    public List<Job> searchJobs(String title, String location,
                                double salaryMin, double salaryMax) {

        return repo.findAll().stream()
                .filter(job -> job.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(job -> job.getLocation().equalsIgnoreCase(location))
                .filter(job -> job.getSalaryMin() >= salaryMin)
                .filter(job -> job.getSalaryMax() <= salaryMax)
                .toList();
    }
}