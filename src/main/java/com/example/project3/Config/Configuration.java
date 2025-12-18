package com.example.project3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@org.springframework.context.annotation.Configuration
@EnableWebSecurity
public class Configuration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(
                        sm -> sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/v1/customer/register",
                                "/api/v1/employee/register"
                        ).permitAll()

                        .requestMatchers(
                                "/api/v1/account/add",
                                "/api/v1/account/update/**",
                                "/api/v1/account/delete/**",
                                "/api/v1/account/activate-account/**",
                                "/api/v1/account/view-account-details/**",
                                "/api/v1/account/get-my-accounts",
                                "/api/v1/account/deposit/**",
                                "/api/v1/account/withdraw/**",
                                "/api/v1/account/transfer-funds/**",
                                "/api/v1/account/block-account/**"
                        ).hasAuthority("CUSTOMER")

                        .requestMatchers(
                                "/api/v1/account/get"
                        ).hasAuthority("ADMIN")

                        .requestMatchers(
                                "/api/v1/customer/get",
                                "/api/v1/customer/update/**",
                                "/api/v1/customer/delete/**"
                        ).hasAuthority("ADMIN")

                        .requestMatchers(
                                "/api/v1/employee/get",
                                "/api/v1/employee/update/**",
                                "/api/v1/employee/delete/**"
                        ).hasAuthority("ADMIN")

                        .anyRequest().authenticated()

                )

                .logout(logout -> logout.logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                ).httpBasic(basic -> {}
                )
                .build();
    }
}
