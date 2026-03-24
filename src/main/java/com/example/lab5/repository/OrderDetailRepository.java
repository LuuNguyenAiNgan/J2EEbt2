package com.example.lab5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.lab5.model.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
}