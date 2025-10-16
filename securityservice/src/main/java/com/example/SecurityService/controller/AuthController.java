package com.example.SecurityService.controller;

import com.example.SecurityService.JWTUtility.JwtService;
import com.example.SecurityService.entity.User;
import com.example.SecurityService.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(Model model,
                            @RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout) {

        if (error != null) {
            model.addAttribute("error", "Invalid username or password!");
        }
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully.");
        }
        return "login";
    }

    // This method will be called AFTER successful Spring Security authentication
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpServletRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        System.out.println("🔐 ===== DASHBOARD ACCESS =====");
        System.out.println("👤 Authenticated user: " + username);

        // Check if we already have a token in session
        String existingToken = (String) request.getSession().getAttribute("token");

        if (existingToken == null) {
            System.out.println("🔄 No JWT token found, generating new one...");

            // Generate JWT token for the authenticated user
            String jwtToken = jwtService.generateToken(username);
            System.out.println("✅ JWT Token generated: " + jwtToken);

            // Store token in session
            request.getSession().setAttribute("token", jwtToken);
            System.out.println("💾 Token stored in session");

            model.addAttribute("token", jwtToken);
        } else {
            System.out.println("✅ Using existing JWT token from session");
            model.addAttribute("token", existingToken);

            // Validate the existing token
            try {
                String extractedUsername = jwtService.extractUsername(existingToken);
                boolean isValid = jwtService.validateToken(existingToken);
                System.out.println("🔍 Token validation - Username: " + extractedUsername + ", Valid: " + isValid);
            } catch (Exception e) {
                System.out.println("❌ Existing token invalid, generating new one...");
                String newToken = jwtService.generateToken(username);
                request.getSession().setAttribute("token", newToken);
                model.addAttribute("token", newToken);
            }
        }

        model.addAttribute("username", username);
        System.out.println("===== DASHBOARD READY =====");

        return "dashboard";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signupSubmit(@ModelAttribute User user, Model model) {
        try {
            System.out.println("👤 Registering user: " + user.getUsername());
            userService.register(user);
            model.addAttribute("success", "Registration successful! Please login.");
            return "login";
        } catch (Exception e) {
            System.out.println("❌ Registration failed: " + e.getMessage());
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            model.addAttribute("user", user);
            return "signup";
        }
    }
}