package com.example.event_ticket_booking.filter;

import com.example.event_ticket_booking.entity.User;
import com.example.event_ticket_booking.repository.UserRepository;
import com.example.event_ticket_booking.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader =
                request.getHeader("Authorization");

        // No Authorization header
        if (authorizationHeader == null ||
                !authorizationHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        String token =
                authorizationHeader.substring(7);

        try {

            // Validate token and get email
            String email =
                    jwtService.extractEmail(token);

            // Find user from database
            User user = userRepository
                    .findByEmail(email)
                    .orElse(null);

            if (user == null) {

                System.out.println(
                        "JWT authentication failed: User not found"
                );

                filterChain.doFilter(request, response);
                return;
            }

            if (!user.isActive()) {

                System.out.println(
                        "JWT authentication failed: User is inactive"
                );

                filterChain.doFilter(request, response);
                return;
            }

            // Create user's authority
            SimpleGrantedAuthority authority =
                    new SimpleGrantedAuthority(
                            "ROLE_" + user.getRole().name()
                    );

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            user.getEmail(),
                            null,
                            List.of(authority)
                    );

            // Set authenticated user
            SecurityContextHolder
                    .getContext()
                    .setAuthentication(authentication);

            System.out.println(
                    "JWT authentication successful: "
                            + user.getEmail()
                            + " | Role: "
                            + user.getRole()
            );

        } catch (Exception exception) {

            System.out.println(
                    "JWT authentication failed: "
                            + exception.getClass().getSimpleName()
                            + " - "
                            + exception.getMessage()
            );
        }

        filterChain.doFilter(request, response);
    }
}