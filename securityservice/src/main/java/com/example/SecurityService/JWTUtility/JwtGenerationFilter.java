package com.example.SecurityService.JWTUtility;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtGenerationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Check if this is a dashboard request and user is authenticated
        if (request.getRequestURI().equals("/dashboard")) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication != null && authentication.isAuthenticated() &&
                    !"anonymousUser".equals(authentication.getPrincipal())) {

                String username = authentication.getName();
                String existingToken = (String) request.getSession().getAttribute("token");

                if (existingToken == null) {
                    System.out.println("🎯 JwtGenerationFilter: Generating token for: " + username);
                    String token = jwtService.generateToken(username);
                    request.getSession().setAttribute("token", token);
                    System.out.println("✅ Token generated and stored by filter");
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}