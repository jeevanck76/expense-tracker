package com.example.expense_tracker.controller;

import com.example.expense_tracker.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    public static class RegistrationForm {
        private String username;
        private String password;
        private String salaryBracket;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getSalaryBracket() {
            return salaryBracket;
        }

        public void setSalaryBracket(String salaryBracket) {
            this.salaryBracket = salaryBracket;
        }
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute RegistrationForm registrationForm, Model model) {
        boolean above = "above".equalsIgnoreCase(registrationForm.getSalaryBracket());
        userService.register(registrationForm.getUsername(), registrationForm.getPassword(), above);
        return "redirect:/login?registered";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
