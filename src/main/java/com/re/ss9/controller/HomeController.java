package com.re.ss9.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        model.addAttribute("message", "Chào mừng " + guestName + "!");
        return "home";
    }
}