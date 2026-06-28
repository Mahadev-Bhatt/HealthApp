package com.vilt.brahmaputra.diet.config;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
//Marks this as a Spring bean so it can be picked up and used in the filter chain
public class JwtAuthFilter extends OncePerRequestFilter {
 // Ensures this filter runs once per request (not multiple times)

 private final JwtUtil jwtUtil;

 // Constructor injection of JwtUtil (helper class for parsing & validating JWTs)
 public JwtAuthFilter(JwtUtil jwtUtil) {
     this.jwtUtil = jwtUtil;
 }

 @Override
 protected void doFilterInternal(HttpServletRequest request,
                                 HttpServletResponse response,
                                 FilterChain filterChain)
         throws ServletException, IOException {

     // Get Authorization header from incoming request
     String authHeader = request.getHeader("Authorization");
     String token = null;
     String userEmail = null;

     // Check if header starts with "Bearer "
     if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
         token = authHeader.substring(7); // Extract actual JWT (remove "Bearer ")
         try {
             // Extract username (email) from token
             userEmail = jwtUtil.extractUsername(token);
         } catch (Exception e) {
             // Invalid token — skip setting authentication
             // (Spring Security will block the request later)
         }
     }

     // If username found and no existing Authentication in SecurityContext
     if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

         // Validate token (check signature + expiry)
         if (jwtUtil.validateTokenSignatureAndExpiry(token)) {

             // 4️⃣ Create an Authentication object for the user
             UsernamePasswordAuthenticationToken authToken =
                     new UsernamePasswordAuthenticationToken(
                             userEmail,                // Principal (username/email)
                             null,                     // No credentials here (JWT already validated)
                             Collections.emptyList()   // No roles/authorities (can be added later)
                     );

             // Attach request details (IP, session, etc.)
             authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

             // Store the Authentication in SecurityContext
             SecurityContextHolder.getContext().setAuthentication(authToken);
         }
     }

     // Continue with the filter chain (go to next filter or controller)
     filterChain.doFilter(request, response);
 }
}
