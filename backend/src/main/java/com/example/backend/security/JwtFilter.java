package com.example.backend.security;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.example.backend.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NonNull FilterChain filterChain)
        throws ServletException, IOException {

        String path = request.getRequestURI();

        // Log per debug
        System.out.println("Request URI: " + path);

        // --- LOGIN, LoginGOOGLE e REGISTER: bypass del filtro ---
        if (path.startsWith("/api/users/login") || path.startsWith("/api/users/register") || path.startsWith("/api/users/login-google") || path.startsWith("/api/product/get-all") || path.startsWith("/api/product/get-by-id") || path.startsWith("/api/product/get-by-id/**")) {
            filterChain.doFilter(request, response);
            return;
        }

        // --- TUTTE LE ALTRE RICHIESTE: verifica JWT dal cookie ---
        String jwtToken = null;
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("jwt".equals(cookie.getName())) {
                    jwtToken = cookie.getValue();
                    break;
                }
            }
        }

        if (jwtToken != null) {
            try {
                String username = jwtService.validateAndGetUsername(jwtToken);
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, null);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"error\": \"JWT non valido\", \"message\": \"" + e.getMessage() + "\"}");
                return;
            }
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"JWT mancante\"}");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
