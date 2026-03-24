package com.example.lab5.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.lab5.model.CartItem;
import com.example.lab5.model.Product;
import com.example.lab5.service.OrderService;
import com.example.lab5.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    // Thêm sản phẩm vào giỏ hàng
    @GetMapping("/cart/add/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();

        if (cart.containsKey(id)) {
            CartItem item = cart.get(id);
            item.setQuantity(item.getQuantity() + 1); // tăng số lượng nếu có
        } else {
            Product product = productService.getProductById(id);
            if (product != null) {
                CartItem item = new CartItem();
                item.setProduct(product);
                item.setQuantity(1);
                cart.put(id, item);
            }
        }

        session.setAttribute("cart", cart);
        return "redirect:/products";
    }

    // Xem giỏ hàng
    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();

        long total = 0;
        for (CartItem item : cart.values()) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart/view"; // template: cart/view.html
    }

    // Thanh toán
    @GetMapping("/cart/checkout")
    public String checkout(HttpSession session) {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute("cart");

        if (cart != null && !cart.isEmpty()) {
            orderService.checkout(cart); // tạo order + order details
            session.removeAttribute("cart"); // xóa giỏ hàng sau khi checkout
        }

        return "redirect:/products"; // quay lại trang danh sách sản phẩm
    }
}