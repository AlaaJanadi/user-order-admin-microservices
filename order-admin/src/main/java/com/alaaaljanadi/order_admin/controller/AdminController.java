package com.alaaaljanadi.order_admin.controller;

import com.alaaaljanadi.order_admin.client.UserWebClient;
import com.alaaaljanadi.order_admin.entity.Order;
import com.alaaaljanadi.order_admin.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private final OrderService oderService;

    public AdminController(OrderService oderService) {
        this.oderService = oderService;
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return oderService.getAllOrders();
    }

    @GetMapping("/orders/{orderId}")
    public Order getOrderById(@PathVariable Long orderId) {
        return oderService.getOrderById(orderId);
    }

    @GetMapping("/users/{userId}/orders")
    public List<Order> getOrdersByUserId(@PathVariable Long userId) {
        return oderService.getOrdersByUserId(userId);
    }
}
