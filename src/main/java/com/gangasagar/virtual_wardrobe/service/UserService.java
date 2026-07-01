package com.gangasagar.virtual_wardrobe.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gangasagar.virtual_wardrobe.dto.request.UserRegistrationRequest;
import com.gangasagar.virtual_wardrobe.dto.response.UserResponse;
import com.gangasagar.virtual_wardrobe.entity.User;
import com.gangasagar.virtual_wardrobe.exception.ResourceAlreadyExistsException;
import com.gangasagar.virtual_wardrobe.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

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

}