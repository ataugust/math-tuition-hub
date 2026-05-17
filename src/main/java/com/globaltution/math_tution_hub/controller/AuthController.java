package com.globaltution.math_tution_hub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("message", "You have been logged out.");
        redirectAttributes.addFlashAttribute("messageType", "alert-info");
        return "redirect:/login";
    }

    // Handle signup form submission
    @PostMapping("/signup")
    public String signup(@RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password,
                         HttpSession session,   
                         @RequestParam String role,
                         RedirectAttributes redirectAttributes) {
        try {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            user.setRole(role);
            userService.register(user);
            redirectAttributes.addFlashAttribute("message", "Signup successful! Please log in.");
            redirectAttributes.addFlashAttribute("messageType", "alert-success");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "alert-danger");
        }
        return "redirect:/login";
    }

    // Handle login form submission
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,   
                        RedirectAttributes redirectAttributes) {
        try {
            User user = userService.login(email, password);
            session.setAttribute("loggedInUser", user);
            redirectAttributes.addFlashAttribute("message", "Welcome, " + user.getName() + "!");
            redirectAttributes.addFlashAttribute("messageType", "alert-success");
            return "redirect:/announcements";   // we'll create this soon
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            redirectAttributes.addFlashAttribute("messageType", "alert-danger");
            return "redirect:/login";
        }
    }
}