package com.restaurant.controller;

import com.restaurant.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String register() { return "register"; }

    @GetMapping("/menu")
    public String menu() { return "menu"; }

    @GetMapping("/orders")
    public String orders() { return "orders"; }

    @GetMapping("/admin")
    public String admin(HttpSession session) {
        Object raw = session.getAttribute("currentUser");
        System.out.println("[/admin] session id=" + session.getId() + ", currentUser=" + raw);

        if (!(raw instanceof User)) {
            System.out.println("[/admin] user == null или не User → редирект на /login");
            return "redirect:/login";
        }
        User user = (User) raw;
        System.out.println("[/admin] user.login=" + user.getLogin() + ", role=" + user.getRole());

        if (user.getRole() != User.Role.ADMIN) {
            System.out.println("[/admin] роль != ADMIN → редирект на /menu");
            return "redirect:/menu";
        }
        return "admin";
    }
}