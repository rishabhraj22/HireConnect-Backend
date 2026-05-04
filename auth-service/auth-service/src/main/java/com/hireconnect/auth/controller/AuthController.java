package com.hireconnect.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hireconnect.auth.dto.LoginRequest;
import com.hireconnect.auth.dto.LoginResponse;
import com.hireconnect.auth.dto.RegisterRequest;
import com.hireconnect.auth.service.AuthService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.registerUser(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
    	return authService.loginUser(request);
    }
    
    @GetMapping("/validate")
    public boolean validate(@RequestParam String token) {
        return authService.validateToken(token);
    }
    
    @PostMapping("/logout")
    public String logout() {
        return authService.logoutUser();
    }
    
    @PostMapping("/refresh")
    public String refresh(@RequestParam String token) {
        return authService.refreshToken(token);
    }
}












