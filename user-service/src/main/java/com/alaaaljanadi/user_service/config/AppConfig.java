package com.alaaaljanadi.user_service.config;

import com.alaaaljanadi.user_service.entity.User;
import com.alaaaljanadi.user_service.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class AppConfig {

    private final UserRepository userRepository;

    public AppConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner run(PasswordEncoder passwordEncoder) {
        return args -> {
            System.out.println("User Service is running...");
            User user1 = new User();
            user1.setEmail("alaa@example.com");
            user1.setPassword(passwordEncoder.encode("password"));
            user1.setRole("ADMIN");

            User user2 = new User();
            user2.setEmail("asem@example.com");
            user2.setPassword(passwordEncoder.encode("password"));
            user2.setRole("USER");

            User user3 = new User();
            user3.setEmail("ammar@example.com");
            user3.setPassword(passwordEncoder.encode("password"));
            user3.setRole("USER");

            if (userRepository.count() == 0) {
                userRepository.saveAll(List.of(user1, user2, user3));
            } else {
                System.out.println("Users already exist in the database.");
            }
        };
    }
}
