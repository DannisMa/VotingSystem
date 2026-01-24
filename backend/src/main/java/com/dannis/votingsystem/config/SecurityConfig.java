package com.dannis.votingsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity  http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())  // Lambda DSL
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/voting/items").permitAll()  // 不需要登入
                .requestMatchers("/api/voting/vote").permitAll()   // 不需要登入
                .anyRequest().authenticated()                       // 其他路徑要登入
            )
            .httpBasic(httpBasic -> {}); // Lambda DSL 方式啟用 Basic Auth

        return http.build();
    }
    
}
