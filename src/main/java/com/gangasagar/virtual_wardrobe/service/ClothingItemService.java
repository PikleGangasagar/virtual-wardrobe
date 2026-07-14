package com.gangasagar.virtual_wardrobe.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gangasagar.virtual_wardrobe.dto.ClothingItemRequest;
import com.gangasagar.virtual_wardrobe.dto.ClothingItemResponse;
import com.gangasagar.virtual_wardrobe.entity.ClothingItem;
import com.gangasagar.virtual_wardrobe.entity.User;
import com.gangasagar.virtual_wardrobe.exception.UserNotFoundException;
import com.gangasagar.virtual_wardrobe.mapper.ClothingItemMapper;
import com.gangasagar.virtual_wardrobe.repository.ClothingItemRepository;
import com.gangasagar.virtual_wardrobe.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClothingItemService {

    private final ClothingItemRepository clothingItemRepository;
    private final UserRepository userRepository;
    private final ClothingItemMapper clothingItemMapper;

    public ClothingItemResponse addClothingItem(Long userId,
                                                ClothingItemRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        ClothingItem clothingItem = new ClothingItem();

        clothingItem.setUser(user);
        clothingItem.setName(request.getName());
        // clothingItem.setCategory(request.getCategory());
        // clothingItem.setColor(request.getColor());
        // clothingItem.setBrand(request.getBrand());
        // clothingItem.setSeason(request.getSeason());
        // clothingItem.setImageUrl(request.getImageUrl());

        ClothingItem savedItem = clothingItemRepository.save(clothingItem);

        return clothingItemMapper.toResponse(savedItem);
    }

    public List<ClothingItemResponse> getUserClothing(Long userId) {

        return clothingItemRepository.findByUserUserId(userId)
                .stream()
                .map(clothingItemMapper::toResponse)
                .collect(Collectors.toList());
    }

}