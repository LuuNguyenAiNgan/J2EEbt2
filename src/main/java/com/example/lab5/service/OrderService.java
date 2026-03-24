package com.example.lab5.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.lab5.model.CartItem;
import com.example.lab5.model.Order;
import com.example.lab5.model.OrderDetail;
import com.example.lab5.repository.OrderDetailRepository;
import com.example.lab5.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    
    public void checkout(Map<Long, CartItem> cart) {

    if (cart == null || cart.isEmpty()) return;

    Order order = new Order();
    order.setOrderDate(new Date());

    List<OrderDetail> details = new ArrayList<>();

    double total = 0.0;

    for (CartItem item : cart.values()) {
        OrderDetail detail = new OrderDetail();
        detail.setProduct(item.getProduct());
        detail.setQuantity(item.getQuantity());
        detail.setPrice(item.getProduct().getPrice());
        detail.setOrder(order);

        total += item.getProduct().getPrice() * item.getQuantity();

        details.add(detail);
    }

    order.setTotal(total);
    order.setOrderDetails(details);

    orderRepository.save(order);
}
}