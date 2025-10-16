package ProfessorService.com.example.securityconfig;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String path = request.getRequestURI();

        // ✅ Skip only REST endpoints (public for Feign clients)
        if (path.startsWith("/api/professors")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 🔒 Apply token check for dashboard pages
        String token = request.getParameter("token");
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        if (token == null || !jwtUtil.validateToken(token)) {
            response.sendRedirect("http://localhost:8088/login");
            return;
        }

        // token valid
        request.setAttribute("username", jwtUtil.getUsername(token));
        filterChain.doFilter(request, response);
    }
}
