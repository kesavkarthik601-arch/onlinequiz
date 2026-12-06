package com.example.onlinequiz.mapper;

import org.springframework.stereotype.Component;

import com.example.onlinequiz.entity.Quiz;
import com.example.onlinequiz.dto.QuizCreateDTO;
import com.example.onlinequiz.dto.QuizResponseDTO;

@Component
public class QuizMapper {

    public Quiz toEntity(QuizCreateDTO dto) {

        Quiz quiz = new Quiz();

        quiz.setTitle(dto.title());
        quiz.setDescription(dto.description());
        quiz.setDurationMinutes(dto.durationMinutes());
        quiz.setActive(true);

        return quiz;
    }

    public QuizResponseDTO toDTO(Quiz quiz) {

        return new QuizResponseDTO(
                quiz.getId(),
                quiz.getTitle(),
                quiz.getDescription(),
                quiz.getDurationMinutes(),
                quiz.isActive(),
                quiz.getQuestions().size()
        );
    }
}