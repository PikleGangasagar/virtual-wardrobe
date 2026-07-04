package com.gangasagar.virtual_wardrobe.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gangasagar.virtual_wardrobe.dto.request.LoginRequest;
import com.gangasagar.virtual_wardrobe.dto.request.UserRegistrationRequest;
import com.gangasagar.virtual_wardrobe.dto.response.LoginResponse;
import com.gangasagar.virtual_wardrobe.dto.response.UserResponse;
import com.gangasagar.virtual_wardrobe.entity.User;
import com.gangasagar.virtual_wardrobe.exception.InvalidCredentialsException;
import com.gangasagar.virtual_wardrobe.exception.ResourceAlreadyExistsException;
import com.gangasagar.virtual_wardrobe.repository.UserRepository;
import com.gangasagar.virtual_wardrobe.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public UserResponse registerUser(UserRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
                throw new ResourceAlreadyExistsException("Email is already registered.");
            }
            
        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();

        response.setUserId(savedUser.getUserId());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setEmail(savedUser.getEmail());
        response.setProfileImageUrl(savedUser.getProfileImageUrl());
        response.setAccountStatus(savedUser.getAccountStatus());
        response.setCreatedAt(savedUser.getCreatedAt());

        return response;
    }


    public LoginResponse loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        String token = jwtService.generateToken(user.getEmail());

        String username = jwtService.extractUsername(token);

        // System.out.println(username);

        System.out.println(jwtService.isTokenValid(token, user.getEmail()));
        
        return new LoginResponse(
            "Login Successful",
            user.getFirstName(),
            user.getEmail(),
            token
        );
    }



}