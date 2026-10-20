package com.restaurant.service;

import com.restaurant.entity.Dish;
import com.restaurant.entity.Order;
import com.restaurant.entity.User;
import com.restaurant.repository.DishRepository;
import com.restaurant.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final DishRepository dishRepository;
    private final Kitchen kitchen;

    public OrderService(OrderRepository orderRepository, DishRepository dishRepository, Kitchen kitchen) {
        this.orderRepository = orderRepository;
        this.dishRepository = dishRepository;
        this.kitchen = kitchen;
    }

    public Order createOrder(User client, List<Long> dishIds) {
        Order order = new Order();
        order.setClient(client);
        List<Dish> dishes = dishRepository.findAllById(dishIds);
        order.setDishes(dishes);

        Order saved = orderRepository.save(order);
        kitchen.submitOrder(saved);
        return saved;
    }

    public List<Order> getOrdersForUser(User user) {
        if (user.getRole() == User.Role.ADMIN) {
            return orderRepository.findAllWithDishes();
        }
        return orderRepository.findByClientId(user.getId());
    }
}