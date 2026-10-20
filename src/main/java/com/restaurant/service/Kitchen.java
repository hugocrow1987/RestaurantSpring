package com.restaurant.service;

import com.restaurant.entity.Order;
import com.restaurant.repository.OrderRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import java.util.concurrent.*;

@Component
public class Kitchen {

    private final OrderRepository orderRepository;
    private final BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();
    private final ExecutorService kitchenWorkers = Executors.newFixedThreadPool(3);

    public Kitchen(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostConstruct
    public void startCooking() {
        for (int i = 1; i <= 3; i++) {
            final int chefId = i;
            kitchenWorkers.submit(() -> {
                while (true) {
                    try {
                        Order order = orderQueue.poll(1, TimeUnit.SECONDS);
                        if (order != null) {
                            cookOrder(order, chefId);
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
        }
        System.out.println("Кухня запущена: 3 повара");
    }

    private void cookOrder(Order order, int chefId) {
        System.out.println("Повар #" + chefId + " начал готовить заказ #" + order.getId());
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        order.setStatus("READY");
        orderRepository.save(order);
        System.out.println("Повар #" + chefId + " закончил заказ #" + order.getId());
    }

    public void submitOrder(Order order) {
        order.setStatus("COOKING");
        orderRepository.save(order);
        orderQueue.offer(order);
        System.out.println("Заказ #" + order.getId() + " передан на кухню");
    }
}