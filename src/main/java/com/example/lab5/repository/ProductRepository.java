package com.example.lab5.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lab5.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}