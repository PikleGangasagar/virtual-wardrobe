package com.gangasagar.virtual_wardrobe.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gangasagar.virtual_wardrobe.dto.ClothingItemRequest;
import com.gangasagar.virtual_wardrobe.dto.ClothingItemResponse;
import com.gangasagar.virtual_wardrobe.service.ClothingItemService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clothing")
@RequiredArgsConstructor
public class ClothingItemController {

    private final ClothingItemService clothingItemService;

    @PostMapping
    public ClothingItemResponse addClothingItem(
            @RequestParam Long userId,
            @RequestBody ClothingItemRequest request) {

        return clothingItemService.addClothingItem(userId, request);
    }

    @GetMapping("/user/{userId}")
    public List<ClothingItemResponse> getUserClothing(
            @PathVariable Long userId) {

        return clothingItemService.getUserClothing(userId);
    }
}