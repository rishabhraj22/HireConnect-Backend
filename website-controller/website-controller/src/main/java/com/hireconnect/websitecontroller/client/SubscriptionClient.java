package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "subscription-service")
public interface SubscriptionClient {

    @PostMapping("/api/subscriptions/subscribe")
    String subscribe(
        @RequestParam("recruiterId") Integer recruiterId,
        @RequestParam("plan") String plan
    );

    @PutMapping("/api/subscriptions/renew/{id}")
    Object renew(@PathVariable Integer id);

    @PutMapping("/api/subscriptions/cancel/{id}")
    String cancel(@PathVariable Integer id);

    @GetMapping("/api/subscriptions/recruiter/{id}")
    Object getByRecruiter(@PathVariable Integer id);

    @GetMapping("/api/subscriptions/invoice/{id}")
    Object getInvoices(@PathVariable Integer id);
}