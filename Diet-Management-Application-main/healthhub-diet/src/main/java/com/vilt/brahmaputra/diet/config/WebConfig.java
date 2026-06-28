package com.vilt.brahmaputra.diet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {

            
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Apply CORS rules to all endpoints (/**)
                        .allowedOrigins("http://localhost:3000") // Allow frontend (React/Angular/Vue) running here
                        .allowedMethods("GET", "POST", "PUT", "DELETE") //Allow only these HTTP methods
                        .allowedHeaders("*"); //Allow all headers (Authorization, Content-Type, etc.)

            }
        };
    }
}



