package com.example.MongoDbRestApiApplicationAuthentication.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-resources/**",
                                "/swagger-ui.html",
                                "/webjars/**"
                        ).permitAll() // ✅ allow unauthenticated access to Swagger
                        .anyRequest().authenticated() // protect other endpoints
                )
                .formLogin(Customizer.withDefaults()) // optional login form
                .httpBasic(Customizer.withDefaults()); // optional basic auth

        return http.build();
    }

}
