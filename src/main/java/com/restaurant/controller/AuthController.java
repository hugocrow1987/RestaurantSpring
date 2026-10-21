package com.restaurant.controller;

import com.restaurant.entity.User;
import com.restaurant.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> credentials, HttpSession session) {
        Optional<User> user = userRepository.findByLogin(credentials.get("login"));
        if (user.isPresent() && user.get().getPassword().equals(credentials.get("password"))) {
            session.setAttribute("currentUser", user.get());
            return "OK";
        }
        return "FAILED";
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setRole(User.Role.CLIENT);
        return userRepository.save(user);
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "OK";
    }
}