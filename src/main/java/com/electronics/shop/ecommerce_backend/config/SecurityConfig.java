package com.electronics.shop.ecommerce_backend.config;

import com.electronics.shop.ecommerce_backend.utils.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // VÙNG TỰ DO: Ai cũng vào được (Login, Register, Xem hàng)
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()

                        // VÙNG NHẠY CẢM: Chỉ ADMIN mới được vào (ví dụ: Quản lý user)
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        // VÙNG CÒN LẠI: Phải ĐĂNG NHẬP (có Token) mới được vào
                        .anyRequest().authenticated()
                );

        // Gắn máy quét vào trước khi xử lý - trước AnonymousAuthenticationFilter để JWT override anonymous
        http.addFilterBefore(jwtFilter, AnonymousAuthenticationFilter.class);

        return http.build();
    }
}