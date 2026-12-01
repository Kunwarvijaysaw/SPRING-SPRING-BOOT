
package com.kvs.main.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.kvs.main.user.entity.Role;
import com.kvs.main.user.entity.User;
import com.kvs.main.user.repository.UserRepository;

@Configuration
public class AdminBootstrap {

    @Value("${app.admin.name:}")
    private String adminName;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Bean
    public CommandLineRunner createFirstAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.existsByRole(Role.ADMIN)) {
                System.out.println("ADMIN account already exists.");
                return;
            }

            if (adminName.isBlank() ||
                adminEmail.isBlank() ||
                adminPassword.isBlank()) {

                System.out.println(
                    "First ADMIN not created. Configure private admin credentials.");
                return;
            }

            User admin = new User(
                adminName,
                adminEmail,
                passwordEncoder.encode(adminPassword),
                Role.ADMIN
            );

            admin.setEnabled(true);
            userRepository.save(admin);

            System.out.println("First ADMIN account created successfully.");
        };
    }
}
