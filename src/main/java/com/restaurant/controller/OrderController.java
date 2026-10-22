package com.restaurant.controller;

import com.restaurant.entity.Order;
import com.restaurant.entity.User;
import com.restaurant.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@RequestBody Map<String, List<Long>> body, HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        return orderService.createOrder(user, body.get("dishIds"));
    }

    @GetMapping
    public List<Order> getMyOrders(HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        return orderService.getOrdersForUser(user);
    }
}