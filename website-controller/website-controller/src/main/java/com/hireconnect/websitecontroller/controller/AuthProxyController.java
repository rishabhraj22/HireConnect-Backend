package com.hireconnect.websitecontroller.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.websitecontroller.client.AuthClient;
import com.hireconnect.websitecontroller.dto.LoginRequest;
import com.hireconnect.websitecontroller.dto.RegisterRequest;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthProxyController {

    @Autowired
    private AuthClient authClient;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authClient.register(request);
    }

    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest request) {
        return authClient.login(request);
    }
}