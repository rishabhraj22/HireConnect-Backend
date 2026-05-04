package com.hireconnect.auth.serviceimpl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hireconnect.auth.dto.LoginRequest;
import com.hireconnect.auth.dto.LoginResponse;
import com.hireconnect.auth.dto.RegisterRequest;
import com.hireconnect.auth.entity.UserCredential;
import com.hireconnect.auth.repository.AuthRepository;
import com.hireconnect.auth.service.AuthService;
import com.hireconnect.auth.util.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthRepository authRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String registerUser(RegisterRequest request) {

        if (authRepository.existsByEmail(request.getEmail())) {
            return "Email already registered";
        }

        UserCredential user = new UserCredential();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setProvider("LOCAL");

        authRepository.save(user);

        return "Registration successful";
    }

    @Override
    public LoginResponse loginUser(LoginRequest request) {

        Optional<UserCredential> optionalUser =
                authRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return new LoginResponse("Invalid email", null, null);
        }

        UserCredential user = optionalUser.get();

        if (passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash())) {

            String token = jwtUtil.generateToken(user.getEmail());

            return new LoginResponse(
                    "Login successful",
                    token,
                    user.getRole()
            );
        }

        return new LoginResponse("Invalid password", null, null);
    }
    
    @Override
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }
    
    @Override
    public String logoutUser() {
        return "Logout successful";
    }
    
    @Override
    public String refreshToken(String token) {

        if (jwtUtil.validateToken(token)) {

            String email = jwtUtil.extractEmail(token);

            return jwtUtil.generateToken(email);
        }

        return "Invalid token";
    }
}