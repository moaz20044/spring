package com.example.first_all;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.first_all.user.custom_user_service;

@Configuration
@EnableWebSecurity
public class security {

    @Bean
    SecurityFilterChain filterChain(
            HttpSecurity http,
            custom_user_service userService
    ) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/user/saveuser").permitAll().requestMatchers("/login").permitAll()
                .anyRequest().permitAll()
            )
            .userDetailsService(userService);
        return http.build();
    }
     @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) throws Exception {

        return configuration.getAuthenticationManager();
    }

@Bean
public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}