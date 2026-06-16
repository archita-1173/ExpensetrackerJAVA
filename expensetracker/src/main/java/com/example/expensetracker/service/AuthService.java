package com.example.expensetracker.service;

import com.example.expensetracker.dto.auth.LoginRequestDTO;
import com.example.expensetracker.dto.auth.RegisterRequestDTO;
import com.example.expensetracker.entity.Role;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequestDTO requestDTO) {

        User user = new User();

        user.setName(requestDTO.getName());

        user.setEmail(requestDTO.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        requestDTO.getPassword()));

        user.setRole(Role.USER);

        userRepository.save(user);

        return "User registered successfully";
    }
    public String login(LoginRequestDTO requestDTO) {

        User user = userRepository
                .findByEmail(requestDTO.getEmail())
                .orElseThrow(
                        () -> new RuntimeException("User not found"));

        boolean matches = passwordEncoder.matches(
                requestDTO.getPassword(),
                user.getPassword());

        if (!matches) {
            throw new RuntimeException("Invalid password");
        }

        return "Login successful";
    }
}