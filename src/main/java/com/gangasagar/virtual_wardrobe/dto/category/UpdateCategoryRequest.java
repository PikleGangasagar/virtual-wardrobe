package com.gangasagar.virtual_wardrobe.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCategoryRequest {

    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 50,
          message = "Category name must be between 2 and 50 characters")
    private String name;

    @Size(max = 255,
          message = "Description cannot exceed 255 characters")
    private String description;

    private String icon;

    private String color;
}
