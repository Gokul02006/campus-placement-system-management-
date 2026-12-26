package com.campus.placement.config;

import com.campus.placement.service.CustomUserDetailsService;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http, CustomUserDetailsService uds) throws Exception {
        http.userDetailsService(uds)
          .authorizeHttpRequests(auth -> auth
            .requestMatchers("/","/register","/css/**","/js/**").permitAll()
            .requestMatchers("/admin/**").hasRole("ADMIN")
            .requestMatchers("/student/**").hasRole("STUDENT")
            .requestMatchers("/recruiter/**").hasRole("RECRUITER")
            .anyRequest().authenticated())
          .formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/dashboard",true).permitAll())
          .logout(logout -> logout.logoutSuccessUrl("/login?logout").permitAll());
        return http.build();
    }
}
