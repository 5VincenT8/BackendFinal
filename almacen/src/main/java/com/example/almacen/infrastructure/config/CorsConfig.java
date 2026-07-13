package com.example.almacen.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // 1. IMPORTANTE: No usar "*" cuando allowCredentials es true
        config.setAllowedOrigins(Arrays.asList("https://fontend-final-tau.vercel.app"));

        // 2. Permitir métodos estándar
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 3. Permitir las cabeceras necesarias
        config.setAllowedHeaders(Arrays.asList("Content-Type", "Authorization"));

        // 4. CRÍTICO: Permitir que el navegador envíe cookies y credenciales
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
