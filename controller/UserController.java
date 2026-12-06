package com.example.onlinequiz.controller;

import com.example.onlinequiz.dto.UserRegisterDTO;
import com.example.onlinequiz.dto.UserResponseDTO;
import com.example.onlinequiz.entity.User;
import com.example.onlinequiz.entity.UserRole;
import com.example.onlinequiz.mapper.UserMapper;
import com.example.onlinequiz.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO registerUser(
            @Valid @RequestBody UserRegisterDTO dto) {

        if (userRepository.existsByEmail(dto.email())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());

        // Temporary only: use BCrypt password hashing before production.
        user.setPassword(dto.password());

        user.setRole(UserRole.STUDENT);

        User savedUser = userRepository.save(user);

        return userMapper.toDTO(savedUser);
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return userMapper.toDTO(user);
    }
}