
package com.kvs.main.security;

import com.kvs.main.security.jwt.JwtAuthenticationFilter;
import com.kvs.main.security.jwt.JwtService;
import com.kvs.main.user.repository.UserRepository;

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

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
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
            .csrf(csrf -> csrf.disable())
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())

            // JWT STATELESS SESSION
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // ROLE-BASED AUTHORIZATION
            .authorizeHttpRequests(auth -> auth

                // PUBLIC: AUTHENTICATION
                .requestMatchers(
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                // ADMIN: MANAGE USERS
                .requestMatchers("/api/admin/**")
                .hasRole("ADMIN")

                // PATIENT: OWN PROFILE
                .requestMatchers("/api/patients/me")
                .hasRole("PATIENT")

                // PATIENT: OWN APPOINTMENT HISTORY
                .requestMatchers(
                    "/api/appointments/my-patient-appointments"
                ).hasRole("PATIENT")

                // DOCTOR: ASSIGNED APPOINTMENTS
                .requestMatchers(
                    "/api/appointments/my-appointments"
                ).hasRole("DOCTOR")

                // PATIENT: BOOK APPOINTMENT
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/appointments/book"
                ).hasRole("PATIENT")

                // PATIENT: CANCEL OWN APPOINTMENT
                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/appointments/*/cancel"
                ).hasRole("PATIENT")

                // ADMIN: VIEW ALL APPOINTMENTS
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/appointments"
                ).hasRole("ADMIN")

                // ADMIN AND DOCTOR: CREATE APPOINTMENTS
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/appointments"
                ).hasAnyRole("ADMIN", "DOCTOR")

                // INDIVIDUAL APPOINTMENT
                // OWNERSHIP CHECKED IN SERVICE
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/appointments/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // ADMIN AND DOCTOR: OTHER APPOINTMENT OPERATIONS
                .requestMatchers("/api/appointments/**")
                .hasAnyRole("ADMIN", "DOCTOR")


                // =========================================
                // MEDICAL RECORDS AUTHORIZATION
                // =========================================

                // PATIENT: VIEW OWN MEDICAL RECORDS
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/medical-records/my-records"
                ).hasRole("PATIENT")

                // VIEW INDIVIDUAL MEDICAL RECORD
                // OWNERSHIP CHECKED IN SERVICE
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/medical-records/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // VIEW RECORDS BY PATIENT ID
                // OWNERSHIP CHECKED IN SERVICE
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/medical-records/patient/*"
                ).hasAnyRole("ADMIN", "DOCTOR", "PATIENT")

                // CREATE, UPDATE AND DELETE MEDICAL RECORDS
                .requestMatchers(
                    "/api/medical-records",
                    "/api/medical-records/**"
                ).hasAnyRole("ADMIN", "DOCTOR")


                // =========================================
                // PATIENT MANAGEMENT
                // =========================================

                // ADMIN AND DOCTOR: PATIENT MANAGEMENT
                .requestMatchers(
                    "/api/patients",
                    "/api/patients/**"
                ).hasAnyRole("ADMIN", "DOCTOR")


                // =========================================
                // DOCTOR MANAGEMENT
                // =========================================

                // ADMIN AND DOCTOR: VIEW DOCTORS
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/doctors",
                    "/api/doctors/**"
                ).hasAnyRole("ADMIN", "DOCTOR")

                // ADMIN ONLY: CREATE DOCTOR
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/doctors"
                ).hasRole("ADMIN")

                // ADMIN ONLY: UPDATE DOCTOR
                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/doctors/**"
                ).hasRole("ADMIN")

                // ADMIN ONLY: DELETE DOCTOR
                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/doctors/**"
                ).hasRole("ADMIN")


                // =========================================
                // DEPARTMENT MANAGEMENT
                // =========================================

                // ADMIN AND DOCTOR: DEPARTMENT MANAGEMENT
                .requestMatchers("/api/departments/**")
                .hasAnyRole("ADMIN", "DOCTOR")


                // ALL OTHER REQUESTS REQUIRE AUTHENTICATION
                .anyRequest().authenticated()
            )

            // JWT AUTHENTICATION FILTER
            .addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
