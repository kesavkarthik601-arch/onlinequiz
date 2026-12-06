package com.example.onlinequiz.mapper;

import org.springframework.stereotype.Component;

import com.example.onlinequiz.entity.User;
import com.example.onlinequiz.dto.UserResponseDTO;

@Component
public class UserMapper {

    public UserResponseDTO toDTO(User user) {

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}