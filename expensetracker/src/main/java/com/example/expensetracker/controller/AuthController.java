package com.example.expensetracker.controller;

import com.example.expensetracker.dto.auth.LoginRequestDTO;
import com.example.expensetracker.dto.auth.RegisterRequestDTO;
import com.example.expensetracker.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequestDTO requestDTO) {

        return authService.register(requestDTO);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequestDTO requestDTO) {

        return authService.login(requestDTO);
    }
}