
package com.example.onlinequiz.dto;

import java.time.LocalDateTime;

public record QuizAttemptStartDTO(

    Long attemptId,
    Long quizId,
    String quizTitle,
    LocalDateTime startedAt,
    Integer durationMinutes

) {
}
