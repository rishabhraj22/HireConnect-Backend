package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hireconnect.websitecontroller.dto.LoginRequest;
import com.hireconnect.websitecontroller.dto.RegisterRequest;

@FeignClient(name = "auth-service", url = "http://localhost:8081")
public interface AuthClient {

    @PostMapping("/auth/register")
    String register(@RequestBody RegisterRequest request);

    @PostMapping("/auth/login")
    Object login(@RequestBody LoginRequest request);
}