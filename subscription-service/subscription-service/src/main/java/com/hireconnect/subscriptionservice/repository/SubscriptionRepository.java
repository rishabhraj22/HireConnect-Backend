package com.hireconnect.subscriptionservice.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hireconnect.subscriptionservice.entity.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {

    List<Subscription> findByRecruiterId(Integer recruiterId);

    List<Subscription> findByStatus(String status);
}