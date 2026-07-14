package com.gangasagar.virtual_wardrobe.mapper;

import org.springframework.stereotype.Component;

import com.gangasagar.virtual_wardrobe.dto.ClothingItemResponse;
import com.gangasagar.virtual_wardrobe.entity.ClothingItem;

@Component
public class ClothingItemMapper {

    public ClothingItemResponse toResponse(ClothingItem clothingItem) {

        ClothingItemResponse response = new ClothingItemResponse();

        // response.setClothingId(clothingItem.getClothingId());
        // response.setName(clothingItem.getName());
        // response.setCategory(clothingItem.getCategory());
        // response.setColor(clothingItem.getColor());
        // response.setBrand(clothingItem.getBrand());
        // response.setSeason(clothingItem.getSeason());
        // response.setImageUrl(clothingItem.getImageUrl());

        return response;
    }

}