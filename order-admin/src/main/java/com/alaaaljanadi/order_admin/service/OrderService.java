package com.alaaaljanadi.order_admin.service;

import com.alaaaljanadi.order_admin.client.UserClient;
import com.alaaaljanadi.order_admin.client.UserWebClient;
import com.alaaaljanadi.order_admin.entity.Order;
import com.alaaaljanadi.order_admin.exception.InvalidRequestException;
import com.alaaaljanadi.order_admin.exception.ResourceNotFoundException;
import com.alaaaljanadi.order_admin.exception.UserNotFoundException;
import com.alaaaljanadi.order_admin.repo.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final UserWebClient userWebClient;

    public OrderService(OrderRepository orderRepository, UserClient userClient, UserWebClient userWebClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
        this.userWebClient = userWebClient;
    }

    public Order createOrder(Long userId, BigDecimal total) {
        if (userId == null) {
            throw new InvalidRequestException("User ID cannot be null");
        }
        if (total == null || total.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidRequestException("Order total must be greater than zero");
        }
        
        if (!userClient.usersExist(userId)) {
            throw new UserNotFoundException(userId);
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus("CREATED");
        order.setTotal(total);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElseThrow(
                () -> new ResourceNotFoundException("Order", "id", orderId)
        );
    }

    public List<Order> getOrdersByUserId(Long userId) {
        if (!userWebClient.userExist(userId)) {
            throw new UserNotFoundException(userId);
        }
        return orderRepository.findByUserId(userId);
    }
}
