package com.investiq.backend.service;

import com.investiq.backend.dto.AuthResponse;
import com.investiq.backend.dto.LoginRequest;
import com.investiq.backend.dto.RegisterRequest;
import com.investiq.backend.entity.Role;
import com.investiq.backend.entity.User;
import com.investiq.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return new AuthResponse("Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(Role.USER);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return new AuthResponse("User registered successfully");
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            return new AuthResponse("User not found");
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return new AuthResponse("Invalid password");
        }

        return new AuthResponse("Login successful");
    }
}