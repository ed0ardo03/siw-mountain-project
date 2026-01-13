package it.uniroma3.siw.siw_montain.security;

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
                .requestMatchers("/", "/mountains", "/mountain/**", "/register", "/css/**", "/js/**", "/favicon.ico").permitAll()
                // URL accessibili a chiunque sia LOGGATO
                .requestMatchers("/deleteMountain/**", "/formUpdateMountain/**", "/deleteReview/**", "/formNewMountain", "/mountain", "/review/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .defaultSuccessUrl("/mountains", true)
                .permitAll()
            )
            .logout(logout -> logout.logoutSuccessUrl("/mountains").permitAll())
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(f -> f.disable()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}