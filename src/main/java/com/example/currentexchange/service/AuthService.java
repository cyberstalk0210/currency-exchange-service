package com.example.currentexchange.service;


import com.example.currentexchange.dto.ApiResponse;
import com.example.currentexchange.dto.LoginDTO;
import com.example.currentexchange.dto.UserDTO;
import com.example.currentexchange.jwtService.JwtService;
import com.example.currentexchange.model.Enums.Role;
import com.example.currentexchange.model.User;
import com.example.currentexchange.repo.AuthRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    private final AuthRepo authRepo;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;


    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthRepo authRepo, JwtService jwtService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.authRepo = authRepo;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    public ApiResponse<?> register(UserDTO userDTO) {
        if (!userDTO.getPassword().equals(userDTO.getPrePassword()))
            return new ApiResponse<>("Passwords do not match");

        if (authRepo.findByUsername(userDTO.getEmail()).isPresent())
            return new ApiResponse<>("Username already exists");

        Set<Role> roles = new HashSet<>();
        User user = new User();
        user.setUsername(userDTO.getCustomerName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        roles.add(Role.USER);
        user.setRole(roles);
        authRepo.save(user);
        return new ApiResponse<>(true,"User registered successfully",200);
    }


    public ResponseEntity<?> login(LoginDTO loginDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDTO.getEmail(),
                        loginDTO.getPassword()
                ));

        User user = (User) authentication.getPrincipal();

        String accessToken = jwtService.generateAccessToken(user);


        return ResponseEntity.ok(accessToken);
    }
}
