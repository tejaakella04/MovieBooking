// src/main/java/com/tcs/gateway/config/CorsConfig.java
package com.tcs.gateway.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter; // ⚠️ Must be 'reactive'
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;


import java.util.Collections;

@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        
        // 1. Allow Angular Frontend
        corsConfig.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
        
        // 2. Allow All Methods (GET, POST, etc.)
        corsConfig.addAllowedMethod("*");
        
        // 3. Allow All Headers (Authorization, Content-Type, etc.)
        corsConfig.addAllowedHeader("*");
        
        // 4. Apply to ALL paths
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);
        
        return new CorsWebFilter(source);
    }
}
