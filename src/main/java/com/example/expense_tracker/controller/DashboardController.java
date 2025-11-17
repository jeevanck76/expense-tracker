package com.example.expense_tracker.controller;

import com.example.expense_tracker.model.User;
import com.example.expense_tracker.repository.UserRepository;
import com.example.expense_tracker.service.TrackerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class DashboardController {

    private final UserRepository userRepository;
    private final TrackerService trackerService;

    public DashboardController(UserRepository userRepository, TrackerService trackerService) {
        this.userRepository = userRepository;
        this.trackerService = trackerService;
    }

    @GetMapping({ "/", "/dashboard" })
    public String dashboard(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(principal.getName()).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("trackers", trackerService.findByOwner(user));
        return "dashboard";
    }

    @PostMapping("/trackers")
    public String createTracker(Principal principal,
            @RequestParam String name,
            @RequestParam double amount) {
        if (principal == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(principal.getName()).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }

        trackerService.createTracker(user, name, amount);
        return "redirect:/dashboard";
    }
}