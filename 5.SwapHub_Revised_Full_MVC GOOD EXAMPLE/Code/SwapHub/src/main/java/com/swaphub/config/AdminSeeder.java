package com.swaphub.config;

import com.swaphub.model.User;
import com.swaphub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        userRepository.findByUsername("adminHZ").orElseGet(() -> {
            User admin = new User();
            admin.setUsername("adminHZ");
            admin.setPassword(passwordEncoder.encode("GoodLuck123"));
            admin.setRole("ADMIN");
            admin.setCredits(0);
            return userRepository.save(admin);
        });
    }
}
