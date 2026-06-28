package com.vilt.brahmaputra.diet.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter; // Custom filter that validates JWT

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint; // Handles 401 Unauthorized

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() // Disable CSRF (not needed for stateless REST APIs)

            .exceptionHandling()
                // Use our custom entry point for handling unauthorized requests
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
            .and()

            .sessionManagement()
                // Force Spring Security to use stateless sessions (no HttpSession)
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()

            .authorizeHttpRequests()
                // Require authentication for ALL requests
                .anyRequest().authenticated();

        // Add our JWT filter before the default UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
