package com.gangasagar.virtual_wardrobe.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gangasagar.virtual_wardrobe.entity.Category;
import com.gangasagar.virtual_wardrobe.entity.User;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByUserAndNameAndActiveTrue(User user, String name);

    List<Category> findAllByUserAndActiveTrue(User user);

    Optional<Category> findByIdAndUserAndActiveTrue(Long id, User user);
    

}