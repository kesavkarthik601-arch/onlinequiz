package com.example.onlinequiz.mapper;

import org.springframework.stereotype.Component;

import com.example.onlinequiz.entity.QuizAttempt;

import com.example.onlinequiz.dto.QuizAttemptStartDTO;
import com.example.onlinequiz.dto.QuizAttemptResponseDTO;

@Component
public class QuizAttemptMapper {

    public QuizAttemptStartDTO toStartDTO(
            QuizAttempt attempt) {

        return new QuizAttemptStartDTO(
                attempt.getId(),
                attempt.getQuiz().getId(),
                attempt.getQuiz().getTitle(),
                attempt.getStartedAt(),
                attempt.getQuiz().getDurationMinutes()
        );
    }

    public QuizAttemptResponseDTO toDTO(
            QuizAttempt attempt) {

        return new QuizAttemptResponseDTO(
                attempt.getId(),
                attempt.getUser().getId(),
                attempt.getUser().getName(),
                attempt.getQuiz().getId(),
                attempt.getQuiz().getTitle(),
                attempt.getTotalQuestions() == null ? 0 : attempt.getTotalQuestions(),
                attempt.getCorrectAnswers() == null ? 0 : attempt.getCorrectAnswers(),
                attempt.getWrongAnswers() == null ? 0 : attempt.getWrongAnswers(),
                attempt.getUnanswered() == null ? 0 : attempt.getUnanswered(),
                attempt.getPercentage() == null ? 0.0 : attempt.getPercentage(),
                attempt.getStatus(),
                attempt.getStartedAt(),
                attempt.getSubmittedAt()
        );
    }
}