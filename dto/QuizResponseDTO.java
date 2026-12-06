
package com.example.onlinequiz.dto;

public record QuizResponseDTO(

    Long id,
    String title,
    String description,
    Integer durationMinutes,
    Boolean active,
    long totalQuestions

) {
}
