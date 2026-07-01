package com.gangasagar.virtual_wardrobe.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClothingItemRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "Category is required")
    @Size(max = 50)
    private String category;

    @Size(max = 50)
    private String color;

    @Size(max = 100)
    private String brand;

    @Size(max = 30)
    private String season;

    // This will come after Cloudinary upload
    @NotBlank(message = "Image URL is required")
    private String imageUrl;
}