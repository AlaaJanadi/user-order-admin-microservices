package com.alaaaljanadi.order_admin.controller;

import com.alaaaljanadi.order_admin.dto.OrderRequestDto;
import com.alaaaljanadi.order_admin.entity.Order;
import com.alaaaljanadi.order_admin.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@Valid @RequestBody OrderRequestDto req) {
        return orderService.createOrder(req.getUserId(), req.getTotal());
    }

}
