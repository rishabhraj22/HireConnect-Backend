package com.hireconnect.jobservice.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hireconnect.jobservice.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByTitleContainingIgnoreCase(String title);

    List<Job> findByCategoryIgnoreCase(String category);

    List<Job> findByLocationIgnoreCase(String location);

    List<Job> findByStatusIgnoreCase(String status);
    
    List<Job> findByPostedBy(Long postedBy);
}