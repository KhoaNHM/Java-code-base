package com.example.template.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Baseline security for the template. See {@code docs/adr/001-security-defaults.md} before hardening.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Permits health and API docs; disables CSRF for stateless JSON APIs. Tighten for production services.
     *
     * @param http security DSL
     * @return filter chain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/actuator/**",
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs",
                        "/v3/api-docs/**")
                    .permitAll()
                .requestMatchers("/api/**")
                    .permitAll()
                .requestMatchers("/error")
                    .permitAll()
                .anyRequest()
                    .denyAll());
        return http.build();
    }
}
