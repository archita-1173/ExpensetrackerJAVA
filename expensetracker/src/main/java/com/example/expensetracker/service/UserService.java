package com.example.expensetracker.service;

import com.example.expensetracker.dto.user.UserRequestDTO;
import com.example.expensetracker.dto.user.UserResponseDTO;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.mapper.UserMapper;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create User
    public UserResponseDTO saveUser(UserRequestDTO requestDTO) {

        User user = UserMapper.toEntity(requestDTO);

        User savedUser = userRepository.save(user);

        return UserMapper.toResponseDTO(savedUser);
    }

    // Get All Users
    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponseDTO)
                .toList();
    }

    // Get User By Id
    public UserResponseDTO getUserById(Integer id) {

        User user = userRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found with id " + id));

        return UserMapper.toResponseDTO(user);
    }

    // Delete User
    public void deleteUser(Integer id) {

        userRepository.deleteById(id);
    }
}