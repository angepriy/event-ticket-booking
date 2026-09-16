package com.example.event_ticket_booking.interceptor;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RequestTimingInterceptor implements HandlerInterceptor {
    private static final String START_TIME = "startTime";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        request.setAttribute(START_TIME, System.currentTimeMillis());

        return true;
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception exception) {

        Long startTime =
                (Long) request.getAttribute(START_TIME);

        long executionTime =
                System.currentTimeMillis() - startTime;

        System.out.println(
                "API: " +
                        request.getMethod() +
                        " " +
                        request.getRequestURI() +
                        " | Status: " +
                        response.getStatus() +
                        " | Execution Time: " +
                        executionTime +
                        " ms"
        );
    }
}
