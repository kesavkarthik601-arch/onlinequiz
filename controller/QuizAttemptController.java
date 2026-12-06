package com.example.onlinequiz.controller;

import com.example.onlinequiz.dto.QuizAttemptStartDTO;
import com.example.onlinequiz.dto.QuizAttemptResponseDTO;
import com.example.onlinequiz.dto.QuizSubmissionDTO;
import com.example.onlinequiz.dto.QuizResultDTO;
import com.example.onlinequiz.mapper.QuizAttemptMapper;
import com.example.onlinequiz.service.QuizAttemptService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attempts")
@RequiredArgsConstructor
public class QuizAttemptController {

    private final QuizAttemptService quizAttemptService;
    private final QuizAttemptMapper quizAttemptMapper;

    @PostMapping("/start")
    public QuizAttemptStartDTO startQuiz(
            @RequestParam Long userId,
            @RequestParam Long quizId) {

        return quizAttemptMapper.toStartDTO(
                quizAttemptService.startQuiz(userId, quizId));
    }

    @PostMapping("/{attemptId}/submit")
    public QuizResultDTO submitQuiz(
            @PathVariable Long attemptId,
            @RequestParam Long userId,
            @Valid @RequestBody QuizSubmissionDTO dto) {

        return quizAttemptService.submitQuiz(
                attemptId,
                userId,
                dto.answers());
    }

    @GetMapping("/user/{userId}")
    public List<QuizAttemptResponseDTO> getAttemptsByUser(
            @PathVariable Long userId) {

        return quizAttemptService.getAttemptsByUser(userId)
                .stream()
                .map(quizAttemptMapper::toDTO)
                .toList();
    }

    @GetMapping("/quiz/{quizId}")
    public List<QuizAttemptResponseDTO> getAttemptsByQuiz(
            @PathVariable Long quizId) {

        return quizAttemptService.getAttemptsByQuiz(quizId)
                .stream()
                .map(quizAttemptMapper::toDTO)
                .toList();
    }

    @GetMapping("/user/{userId}/quiz/{quizId}")
    public List<QuizAttemptResponseDTO> getAttemptsByUserAndQuiz(
            @PathVariable Long userId,
            @PathVariable Long quizId) {

        return quizAttemptService
                .getAttemptsByUserAndQuiz(userId, quizId)
                .stream()
                .map(quizAttemptMapper::toDTO)
                .toList();
    }
}