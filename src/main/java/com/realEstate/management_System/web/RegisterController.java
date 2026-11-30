package com.realEstate.management_System.web;

import com.realEstate.management_System.domain.enums.Role;
import com.realEstate.management_System.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String form(Model model) {
        model.addAttribute("roles", Role.values());
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           @RequestParam String role,
                           Model model) {
        String error = null;

        if (!password.equals(confirmPassword)) {
            error = "Passwords do not match.";
        } else {
            try {
                userService.register(fullName, email, password, Role.valueOf(role));
            } catch (IllegalArgumentException e) {
                error = e.getMessage();
            }
        }

        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            model.addAttribute("roles", Role.values());
            return "register";
        }
        return "redirect:/login?registered";
    }
}