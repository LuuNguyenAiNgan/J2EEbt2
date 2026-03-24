package com.example.lab5.model;

import lombok.Data;

@Data
public class CartItem {
    private Product product;
    private int quantity;
}