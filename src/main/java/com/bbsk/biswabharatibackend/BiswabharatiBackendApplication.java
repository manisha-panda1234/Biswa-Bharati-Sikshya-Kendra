package com.bbsk.biswabharatibackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.bbsk.biswabharatibackend.entity.Admin;
import com.bbsk.biswabharatibackend.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BiswabharatiBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BiswabharatiBackendApplication.class, args);
    }
        @Bean
        public CommandLineRunner createAdmin(
                AdminRepository adminRepository,
                PasswordEncoder passwordEncoder) {

            return args -> {

                if (adminRepository.findByUsername("bbskadmin").isEmpty()) {

                    Admin admin = new Admin();

                    admin.setUsername("bbskadmin");

                    admin.setPassword(
                            passwordEncoder.encode("root")
                    );

                    adminRepository.save(admin);

                    System.out.println("BBSK Admin created successfully!");

                } else {

                    System.out.println("BBSK Admin already exists!");

                }
            };
        }
    }


