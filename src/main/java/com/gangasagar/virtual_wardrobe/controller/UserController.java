package com.gangasagar.virtual_wardrobe.controller;

import com.gangasagar.virtual_wardrobe.dto.request.LoginRequest;
import com.gangasagar.virtual_wardrobe.dto.request.UserRegistrationRequest;
import com.gangasagar.virtual_wardrobe.dto.response.LoginResponse;
import com.gangasagar.virtual_wardrobe.dto.response.UserResponse;
import com.gangasagar.virtual_wardrobe.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse registerUser(@Valid @RequestBody UserRegistrationRequest request) {

        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public LoginResponse loginUser(@Valid @RequestBody LoginRequest request) {

        return userService.loginUser(request);
    }

    @GetMapping("/test")
    public String test() {
        return "JWT Authentication Successful!";
    }


}