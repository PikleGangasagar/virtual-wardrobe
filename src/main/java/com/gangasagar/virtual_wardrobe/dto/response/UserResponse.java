package com.gangasagar.virtual_wardrobe.dto.response;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse {

    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String profileImageUrl;

    private String accountStatus;

    private LocalDateTime createdAt;
}