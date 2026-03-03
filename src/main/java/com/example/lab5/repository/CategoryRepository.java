package com.example.lab5.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lab5.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}