package com.hireconnect.auth.service;

import com.hireconnect.auth.dto.LoginRequest;
import com.hireconnect.auth.dto.LoginResponse;
import com.hireconnect.auth.dto.RegisterRequest;

public interface AuthService {

    String registerUser(RegisterRequest request);

    LoginResponse loginUser(LoginRequest request);
    
    boolean validateToken(String token);
    
    String logoutUser();
    
    String refreshToken(String token);
}