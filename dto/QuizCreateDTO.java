
package com.example.onlinequiz.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuizCreateDTO(

    @NotBlank(message = "Quiz title is required")
    @Size(max = 150)
    String title,

    @Size(max = 1000)
    String description,

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    Integer durationMinutes

) {
}
