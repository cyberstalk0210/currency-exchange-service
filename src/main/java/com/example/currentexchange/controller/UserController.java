package com.example.currentexchange.controller;

import com.example.currentexchange.model.Enums.Role;
import com.example.currentexchange.model.User;
import com.example.currentexchange.repo.AuthRepo;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserController {

    private final AuthRepo userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initAdmin() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            Set<Role> roles = new HashSet<>();
            roles.add(Role.ADMIN);
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .email("admin@gmail.com")
                    .role(roles)
                    .build();
            userRepository.save(admin);
            System.out.println("Admin foydalanuvchi yaratildi");
        }
    }
}