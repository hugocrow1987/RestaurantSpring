package com.restaurant.config;

import com.restaurant.entity.User;
import com.restaurant.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void init() {
        if (userRepository.findByLogin("admin").isEmpty()) {
            User admin = new User("admin", "admin123", User.Role.ADMIN, "");
            userRepository.save(admin);
            System.out.println("Админ создан: admin / admin123");
        }
    }
}