
package com.kvs.main.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import com.kvs.main.security.jwt.JwtAuthenticationFilter;
import com.kvs.main.security.jwt.JwtService;
import com.kvs.main.user.repository.UserRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // CORS CONFIGURATION
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(
                List.of("http://localhost:5173"));

        config.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        config.setAllowedHeaders(
                List.of("*"));

        config.setAllowCredentials(true);

        org.springframework.web.cors.UrlBasedCorsConfigurationSource source =
                new org.springframework.web.cors.UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService,
            UserDetailsService userDetailsService,
            UserRepository userRepository) throws Exception {

        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(
                        jwtService,
                        userDetailsService,
                        userRepository
                );

        http
            // ENABLE CORS
            .cors(cors -> cors.configurationSource(
                    corsConfigurationSource()))

            .csrf(csrf -> csrf.disable())

            .formLogin(form -> form.disable())

            .httpBasic(basic -> basic.disable())

            // JWT STATELESS SESSION
            .sessionManagement(session -> session
                    .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // ROLE-BASED AUTHORIZATION
            .authorizeHttpRequests(auth -> auth

                // PUBLIC AUTHENTICATION
                .requestMatchers(
                        "/api/auth/register",
                        "/api/auth/login"
                ).permitAll()

                // ADMIN
                .requestMatchers("/api/admin/**")
                .hasRole("ADMIN")

                // PATIENT VIEW OWN PROFILE
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/patients/me"
                ).hasRole("PATIENT")

                // PATIENT UPDATE OWN PROFILE
                .requestMatchers(
                        HttpMethod.PUT,
                        "/api/patients/me"
                ).hasRole("PATIENT")

                // PATIENT APPOINTMENTS
                .requestMatchers(
                        "/api/appointments/my-patient-appointments"
                ).hasRole("PATIENT")

                // DOCTOR APPOINTMENTS
                .requestMatchers(
                        "/api/appointments/my-appointments"
                ).hasRole("DOCTOR")

                // PATIENT BOOK APPOINTMENT
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/appointments/book"
                ).hasRole("PATIENT")

                // PATIENT CANCEL APPOINTMENT
                .requestMatchers(
                        HttpMethod.PUT,
                        "/api/appointments/*/cancel"
                ).hasRole("PATIENT")

                // ADMIN VIEW ALL APPOINTMENTS
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/appointments"
                ).hasRole("ADMIN")

                // ADMIN AND DOCTOR CREATE APPOINTMENTS
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/appointments"
                ).hasAnyRole("ADMIN", "DOCTOR")

                // VIEW INDIVIDUAL APPOINTMENT
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/appointments/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // OTHER APPOINTMENT OPERATIONS
                .requestMatchers("/api/appointments/**")
                .hasAnyRole("ADMIN", "DOCTOR")

                // PATIENT VIEW OWN MEDICAL RECORDS
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/medical-records/my-records"
                ).hasRole("PATIENT")

                // VIEW INDIVIDUAL MEDICAL RECORD
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/medical-records/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // VIEW RECORDS BY PATIENT ID
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/medical-records/patient/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // MEDICAL RECORD MANAGEMENT
                .requestMatchers(
                        "/api/medical-records",
                        "/api/medical-records/**"
                ).hasAnyRole("ADMIN", "DOCTOR")

                // PATIENT MANAGEMENT
                .requestMatchers(
                        "/api/patients",
                        "/api/patients/**"
                ).hasAnyRole("ADMIN", "DOCTOR")

                // VIEW DOCTORS - ADMIN, DOCTOR AND PATIENT
                .requestMatchers(
                        HttpMethod.GET,
                        "/api/doctors",
                        "/api/doctors/**"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // CREATE DOCTOR - ADMIN ONLY
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/doctors"
                ).hasRole("ADMIN")

                // UPDATE DOCTOR - ADMIN ONLY
                .requestMatchers(
                        HttpMethod.PUT,
                        "/api/doctors/**"
                ).hasRole("ADMIN")

                // DELETE DOCTOR - ADMIN ONLY
                .requestMatchers(
                        HttpMethod.DELETE,
                        "/api/doctors/**"
                ).hasRole("ADMIN")

                // DEPARTMENT MANAGEMENT
                .requestMatchers("/api/departments/**")
                .hasAnyRole("ADMIN", "DOCTOR")

                // ALL OTHER REQUESTS
                .anyRequest().authenticated()
            )

            // JWT FILTER
            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
