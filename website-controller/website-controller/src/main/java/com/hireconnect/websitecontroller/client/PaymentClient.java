package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    @PostMapping("/payment/create-order")
    Object createOrder(@RequestParam int amount);

    @PostMapping("/payment/verify")
    Object verifyPayment(@RequestBody Map<String, String> data);
}