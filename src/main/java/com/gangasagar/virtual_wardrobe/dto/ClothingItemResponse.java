package com.gangasagar.virtual_wardrobe.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClothingItemResponse {

    private Long clothingId;

    private String name;

    private String category;

    private String color;

    private String brand;

    private String season;

    private String imageUrl;
}