package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.User;
import com.smartcity.smartcityguide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @GetMapping
    public String profilePage(@AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow();
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/update-name")
    public String updateName(@AuthenticationPrincipal UserDetails userDetails,
                             @RequestParam String name,
                             RedirectAttributes redirectAttributes) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow();
        user.setName(name);
        userRepository.save(user);
        redirectAttributes.addFlashAttribute("successMsg", "Name updated successfully.");
        return "redirect:/profile";
    }

    @PostMapping("/update-password")
    public String updatePassword(@AuthenticationPrincipal UserDetails userDetails,
                                 @RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 RedirectAttributes redirectAttributes) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow();

        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            redirectAttributes.addFlashAttribute("errorMsg", "Current password is incorrect.");
            return "redirect:/profile";
        }

        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("errorMsg", "New passwords do not match.");
            return "redirect:/profile";
        }

        if (newPassword.length() < 8) {
            redirectAttributes.addFlashAttribute("errorMsg", "Password must be at least 8 characters.");
            return "redirect:/profile";
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        redirectAttributes.addFlashAttribute("successMsg", "Password updated successfully.");
        return "redirect:/profile";
    }
}