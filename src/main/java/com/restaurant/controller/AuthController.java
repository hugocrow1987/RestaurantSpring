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
    public String register(@RequestBody User user, HttpSession session) {

        if (user.getLogin() == null || user.getLogin().isBlank()) {
            return "EMPTY_LOGIN";
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            return "EMPTY_PASSWORD";
        }

        if (userRepository.findByLogin(user.getLogin()).isPresent()) {
            return "LOGIN_TAKEN";
        }

        user.setRole(User.Role.CLIENT);
        User saved = userRepository.save(user);

        session.setAttribute("currentUser", saved);
        return "OK";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "OK";
    }

    @GetMapping("/me")
    public User me(HttpSession session) {
        return (User) session.getAttribute("currentUser");
    }
}