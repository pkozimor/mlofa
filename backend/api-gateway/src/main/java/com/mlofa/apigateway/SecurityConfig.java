package com.mlofa.apigateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.RedirectServerAuthenticationSuccessHandler;

/**
 * Security configuration for API Gateway.
 * Supports two authentication flows:
 * 1. OAuth2 Login (server-side) - for server-to-server calls
 * 2. JWT Resource Server - for frontend (Angular) Bearer tokens
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        // After successful login, redirect to frontend URL
        // In production: https://mlofa.com
        // In development: http://localhost:4200
        var successHandler = new RedirectServerAuthenticationSuccessHandler(
            System.getenv().getOrDefault("FRONTEND_URL", "http://localhost:4200")
        );

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/actuator/**", "/diagnostic/**").permitAll()
                        .pathMatchers("/api/**").authenticated()
                        .anyExchange().denyAll()
                )
                .oauth2Login(oauth2 -> oauth2.authenticationSuccessHandler(successHandler))
                .oauth2Client(org.springframework.security.config.Customizer.withDefaults())
                // Dodanie Resource Server - waliduje JWT tokeny w nagłówku Authorization: Bearer
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(org.springframework.security.config.Customizer.withDefaults())
                )
                .build();
    }
}
