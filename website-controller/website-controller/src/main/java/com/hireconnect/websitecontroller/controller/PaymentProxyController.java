package com.hireconnect.websitecontroller.controller;

import com.hireconnect.websitecontroller.client.PaymentClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/payment")
@CrossOrigin("*")
public class PaymentProxyController {

    @Autowired
    private PaymentClient paymentClient;

    @PostMapping("/create-order")
    public Object createOrder(@RequestParam int amount) {
        return paymentClient.createOrder(amount);
    }

    @PostMapping("/verify")
    public Object verify(@RequestBody Map<String, String> data) {
        return paymentClient.verifyPayment(data);
    }
    
    @GetMapping("/test")
    public String test() {
        return "Payment Proxy Working";
    }
}