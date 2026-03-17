package com.example.CourseRegistration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                    // ADMIN
                    .requestMatchers("/admin/**").hasRole("ADMIN")

                    // STUDENT
                    .requestMatchers("/enroll/**", "/my-courses")
                    .hasRole("STUDENT")

                    // PUBLIC
                    .requestMatchers("/", "/home", "/register", "/search")
                    .permitAll()

                    .anyRequest().authenticated()
            )

            // LOGIN mặc định
            .formLogin(form -> form
                    .defaultSuccessUrl("/home", true)
                    .permitAll()
            )
            

            // LOGOUT
            .logout(logout -> logout
                    .logoutSuccessUrl("/login")
                    .permitAll()
            )

            // Tắt CSRF cho dễ test
            .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

}