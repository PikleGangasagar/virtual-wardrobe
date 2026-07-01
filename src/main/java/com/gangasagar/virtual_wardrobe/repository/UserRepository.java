package com.gangasagar.virtual_wardrobe.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gangasagar.virtual_wardrobe.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);


}
