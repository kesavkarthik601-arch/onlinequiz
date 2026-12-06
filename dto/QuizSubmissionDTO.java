
package com.example.onlinequiz.dto;

import java.util.Map;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record QuizSubmissionDTO(

    @NotNull(message = "Answers cannot be null")
    Map<
        @NotNull @Positive Long,
        @Pattern(
            regexp = "[ABCD]",
            message = "Answer must be A, B, C, or D"
        ) String
    > answers

) {
}
