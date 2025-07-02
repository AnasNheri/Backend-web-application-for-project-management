package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")           // Applique CORS à toutes les routes
                        .allowedOrigins("http://localhost:4200") // Autorise Angular (port 4200)
                        .allowedMethods("*")         // Autorise toutes les méthodes HTTP (GET, POST...)
                        .allowedHeaders("*")         // Autorise tous les headers
                        .allowCredentials(true);     // Autorise l’envoi de cookies/token
            }
        };
    }
}