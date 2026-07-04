package com.gangasagar.virtual_wardrobe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private String message;

    private String firstName;

    private String email;

    private String token;
}