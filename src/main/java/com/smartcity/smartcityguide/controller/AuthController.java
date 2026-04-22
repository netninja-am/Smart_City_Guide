package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String handleForgotPassword(@RequestParam String email, Model model) {
        if (!authService.emailExists(email)) {
            model.addAttribute("errorMsg", "No account found with that email.");
            return "auth/forgot-password";
        }
        
        try {
            boolean sent = authService.sendPasswordResetEmail(email);
            if (sent) {
                model.addAttribute("successMsg", "Reset link sent! Check your inbox.");
            } else {
                model.addAttribute("errorMsg", "Server email settings are unconfigured, but a test reset link has been printed to your IDE's console!");
            }
        } catch (Exception e) {
            model.addAttribute("errorMsg", "System error: " + e.getMessage());
        }
        
        return "auth/forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetPasswordPage(@RequestParam String token, Model model) {
        model.addAttribute("token", token);
        return "auth/reset-password";
    }

    @PostMapping("/reset-password")
    public String handleResetPassword(@RequestParam String token,
                                      @RequestParam String password,
                                      @RequestParam String confirmPassword,
                                      Model model) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("token", token);
            model.addAttribute("errorMsg", "Passwords do not match.");
            return "auth/reset-password";
        }
        String result = authService.resetPassword(token, password);
        if (result.equals("success")) {
            return "redirect:/login?reset=true";
        } else if (result.equals("expired")) {
            model.addAttribute("errorMsg", "This reset link has expired. Please request a new one.");
        } else {
            model.addAttribute("errorMsg", "Invalid reset link.");
        }
        model.addAttribute("token", token);
        return "auth/reset-password";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "auth/access-denied";
    }
    @GetMapping("/register")
    public String registerPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String handleRegister(@RequestParam String name,
                                 @RequestParam String email,
                                 @RequestParam String password,
                                 @RequestParam String confirmPassword,
                                 Model model) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMsg", "Passwords do not match.");
            return "auth/register";
        }

        if (password.length() < 8) {
            model.addAttribute("errorMsg", "Password must be at least 8 characters.");
            return "auth/register";
        }

        if (authService.emailExists(email)) {
            model.addAttribute("errorMsg", "An account with this email already exists.");
            return "auth/register";
        }

        authService.registerUser(name, email, password);
        return "redirect:/login?registered=true";
    }
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            @RequestParam(required = false) String reset,
                            @RequestParam(required = false) String registered,
                            Model model) {
        if (error != null) model.addAttribute("errorMsg", "Invalid email or password.");
        if (logout != null) model.addAttribute("successMsg", "You have been logged out successfully.");
        if (reset != null) model.addAttribute("successMsg", "Password reset successful. Please log in.");
        if (registered != null) model.addAttribute("successMsg", "Account created! Please log in.");
        return "auth/login";
    }
}
