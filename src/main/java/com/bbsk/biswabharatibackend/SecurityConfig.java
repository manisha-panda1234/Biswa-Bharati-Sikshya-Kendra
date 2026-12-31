package com.bbsk.biswabharatibackend;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authentication.AuthenticationProvider;
import com.bbsk.biswabharatibackend.service.CustomUserDetailsService;

    @Configuration
    public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(
                HttpSecurity http,
                AuthenticationProvider authenticationProvider) throws Exception {

            http
                    .authenticationProvider(authenticationProvider)
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/admin/**").authenticated()
                            .anyRequest().permitAll()
                    )
                    .formLogin(form -> form
                            .loginPage("/admin-login")
                            .loginProcessingUrl("/login")
                            .defaultSuccessUrl("/admin/dashboard", true)
                            .failureUrl("/admin-login?error")
                            .permitAll()
                    );

            return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }
        @Bean
        public AuthenticationProvider authenticationProvider(
                CustomUserDetailsService userDetailsService,
                PasswordEncoder passwordEncoder) {

            DaoAuthenticationProvider provider =
                    new DaoAuthenticationProvider(userDetailsService);

            provider.setPasswordEncoder(passwordEncoder);

            return provider;
        }
    }


