package com.gangasagar.virtual_wardrobe.service;

import java.lang.foreign.Linker.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gangasagar.virtual_wardrobe.dto.category.CategoryResponse;
import com.gangasagar.virtual_wardrobe.dto.category.CreateCategoryRequest;
import com.gangasagar.virtual_wardrobe.dto.category.UpdateCategoryRequest;
import com.gangasagar.virtual_wardrobe.entity.Category;
import com.gangasagar.virtual_wardrobe.entity.User;
import com.gangasagar.virtual_wardrobe.exception.CategoryAlreadyExistsException;
import com.gangasagar.virtual_wardrobe.exception.CategoryNotFoundException;
import com.gangasagar.virtual_wardrobe.repository.CategoryRepository;
import com.gangasagar.virtual_wardrobe.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    private final UserRepository userRepository;


    private CategoryResponse mapToResponse(Category category) {

        CategoryResponse response = new CategoryResponse();

        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        response.setIcon(category.getIcon());
        response.setColor(category.getColor());
        response.setActive(category.getActive());

        return response;
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }

        return optionalUser.get();
    }


    public CategoryResponse createCategory(CreateCategoryRequest request){

        Authentication authentication =
        SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User not found");
        }

        User user = optionalUser.get();

        Optional<Category> optionalCategory =
        categoryRepository.findByUserAndNameAndActiveTrue(
                user,
                request.getName()
        );

        if (optionalCategory.isPresent()) {
            throw new CategoryAlreadyExistsException("Category already exists");
        }

        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setIcon(request.getIcon());
        category.setColor(request.getColor());
        category.setActive(true);
        category.setUser(user);

        Category savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }


   public List<CategoryResponse> getAllCategories() {

        User user = getCurrentUser();

        List<Category> allCategories =
                categoryRepository.findAllByUserAndActiveTrue(user);

        if (allCategories.isEmpty()) {
            throw new RuntimeException("No categories available for this user");
        }

        List<CategoryResponse> response = new ArrayList<>();

        for (Category category : allCategories) {
            response.add(mapToResponse(category));
        }

        return response;
    }

    public CategoryResponse updateCategory(Long categoryId, UpdateCategoryRequest request) {
         User user = getCurrentUser();

        Optional<Category> optionalCategory =
        categoryRepository.findByIdAndUserAndActiveTrue(categoryId, user);

        if (optionalCategory.isEmpty()) {
            throw new CategoryNotFoundException("Category not found");
        }


        Optional<Category> duplicateCategory =
        categoryRepository.findByUserAndNameAndActiveTrue(
                user,
                request.getName()
        );

        if (duplicateCategory.isPresent() && !duplicateCategory.get().getId().equals(categoryId)) {

            throw new CategoryAlreadyExistsException("Category already exists");
        }

        Category category = optionalCategory.get();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setIcon(request.getIcon());
        category.setColor(request.getColor());

        Category updateCategory = categoryRepository.save(category);

        return mapToResponse(updateCategory);
    }

    public CategoryResponse deleteCategory(Long categoryId) {

        User user = getCurrentUser();

        Optional<Category> optionalCategory = categoryRepository.findByIdAndUserAndActiveTrue(categoryId, user);

        if(optionalCategory.isEmpty()){

            throw new CategoryNotFoundException("Category not found");

        }

        Category category = optionalCategory.get();

        category.setActive(false);

        Category deletedCategory = categoryRepository.save(category);

        return mapToResponse(deletedCategory);
    }

}
