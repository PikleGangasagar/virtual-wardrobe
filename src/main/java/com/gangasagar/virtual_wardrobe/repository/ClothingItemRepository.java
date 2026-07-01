package com.gangasagar.virtual_wardrobe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gangasagar.virtual_wardrobe.entity.ClothingItem;

public interface ClothingItemRepository
        extends JpaRepository<ClothingItem, Long> {

    List<ClothingItem> findByUserUserId(Long userId);

    List<ClothingItem> findByUserUserIdAndCategory(Long userId, String category);

}