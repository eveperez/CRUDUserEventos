package com.mx.EventosSeg.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            // Desactivar csrf
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {}) // Activa cors
            .authorizeHttpRequests(auth -> auth
                // Rutas sin autenticacion
                .requestMatchers("/auth/**").permitAll()
                // Listar eventos es publico
                .requestMatchers(HttpMethod.GET, "/eventos").permitAll()
                // Lo demas requiere autenticacion
                .anyRequest().authenticated()
            )

            .httpBasic(Customizer.withDefaults())
            .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}