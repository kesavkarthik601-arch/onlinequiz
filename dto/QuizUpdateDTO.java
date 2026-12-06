
package com.example.onlinequiz.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuizUpdateDTO(

    @NotBlank(message = "Quiz title is required")
    @Size(max = 150)
    String title,

    @Size(max = 1000)
    String description,

    @NotNull
    @Min(1)
    Integer durationMinutes,

    @NotNull
    Boolean active

) {
}
