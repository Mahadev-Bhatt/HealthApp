package com.vilt.brahmaputra.diet.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;

@Component
//Marks this class as a Spring bean so Spring Security can pick it up
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    // This method is triggered whenever an unauthorized request is made
    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException)
            throws IOException, ServletException {
        
        // Set HTTP status to 401 Unauthorized
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // Return response in JSON format
        response.setContentType("application/json");

        // Write error message into response body
        PrintWriter writer = response.getWriter();
        writer.write("{\"error\":\"Unauthorized\",\"message\":\"" 
                     + authException.getMessage() + "\"}");
        writer.flush();
    }
}
