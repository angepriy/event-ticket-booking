package com.example.event_ticket_booking.filter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String requestId = UUID.randomUUID().toString();

        response.setHeader("X-Request-ID", requestId);

        System.out.println(
                "Request: " +
                        request.getMethod() +
                        " " +
                        request.getRequestURI() +
                        " | Request ID: " +
                        requestId
        );

        filterChain.doFilter(request, response);
    }
}
