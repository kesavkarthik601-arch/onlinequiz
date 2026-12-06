
package com.example.onlinequiz.dto;

import com.example.onlinequiz.entity.UserRole;

public record UserResponseDTO(

    Long id,
    String name,
    String email,
    UserRole role

) {
}
