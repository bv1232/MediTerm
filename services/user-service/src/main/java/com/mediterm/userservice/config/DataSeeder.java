package com.mediterm.userservice.config;

import com.mediterm.userservice.entity.User;
import com.mediterm.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(User.builder()
                        .username("admin")
                        .email("admin@mediterm.com")
                        .password("admin123")
                        .build());

                userRepository.save(User.builder()
                        .username("patient1")
                        .email("patient1@mediterm.com")
                        .password("test123")
                        .build());
            }
        };
    }
}