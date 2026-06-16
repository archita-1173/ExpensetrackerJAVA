package com.example.expensetracker.controller;

import com.example.expensetracker.dto.user.UserRequestDTO;
import com.example.expensetracker.dto.user.UserResponseDTO;
import com.example.expensetracker.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Create User
    @PostMapping
    public UserResponseDTO addUser(
            @RequestBody UserRequestDTO requestDTO) {

        return userService.saveUser(requestDTO);
    }

    // Get All Users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {

        return userService.getAllUsers();
    }

    // Get User By Id
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(
            @PathVariable Integer id) {

        return userService.getUserById(id);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public void deleteUser(
            @PathVariable Integer id) {

        userService.deleteUser(id);
    }
}