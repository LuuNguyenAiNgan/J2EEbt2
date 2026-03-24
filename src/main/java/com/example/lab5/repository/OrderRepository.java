package com.example.lab5.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lab5.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}