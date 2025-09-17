package com.school.backend.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String role = request.getHeader("X-Role");

        // Only restrict student modification endpoints
        String uri = request.getRequestURI();
        String method = request.getMethod();

        if (uri.startsWith("/api/students") && (method.equals("POST") || method.equals("PUT") || method.equals("DELETE"))) {
            if (role == null || !role.equalsIgnoreCase("teacher")) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("Access denied: Only teachers can modify student data");
                return false;
            }
        }

        return true; // allow request if valid
    }
}
