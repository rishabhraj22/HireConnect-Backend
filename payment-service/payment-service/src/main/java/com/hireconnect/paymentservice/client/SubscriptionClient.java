package com.hireconnect.paymentservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "subscription-service")
public interface SubscriptionClient {

    @PostMapping("/api/subscriptions/subscribe")
    String activatePlan(
        @RequestParam("recruiterId") Integer recruiterId,
        @RequestParam("plan") String plan
    );
}