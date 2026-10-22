package com.restaurant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String login() {
        return "login"; // ищет login.html в templates
    }

    @GetMapping("/menu")
    public String menu() {
        return "menu";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }
}