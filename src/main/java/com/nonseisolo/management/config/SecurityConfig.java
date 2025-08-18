package com.nonseisolo.management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/persons/**").authenticated()
                        .anyRequest().permitAll()
                )
                .formLogin(Customizer.withDefaults()
                )
                .logout(LogoutConfigurer::permitAll)
                .csrf(Customizer.withDefaults());

        return http.build();
    }


}