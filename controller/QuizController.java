package com.example.onlinequiz.controller;

import com.example.onlinequiz.dto.QuizCreateDTO;
import com.example.onlinequiz.dto.QuizResponseDTO;
import com.example.onlinequiz.dto.QuizUpdateDTO;
import com.example.onlinequiz.entity.Quiz;
import com.example.onlinequiz.mapper.QuizMapper;
import com.example.onlinequiz.service.QuizService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;
    private final QuizMapper quizMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuizResponseDTO createQuiz(
            @Valid @RequestBody QuizCreateDTO dto) {

        Quiz quiz = quizMapper.toEntity(dto);

        Quiz savedQuiz = quizService.createQuiz(quiz);

        return quizMapper.toDTO(savedQuiz);
    }

    @GetMapping
    public List<QuizResponseDTO> getAllQuizzes() {

        return quizService.getAllQuizzes()
                .stream()
                .map(quizMapper::toDTO)
                .toList();
    }

    @GetMapping("/active")
    public List<QuizResponseDTO> getActiveQuizzes() {

        return quizService.getActiveQuizzes()
                .stream()
                .map(quizMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public QuizResponseDTO getQuizById(@PathVariable Long id) {

        return quizMapper.toDTO(
                quizService.getQuizById(id));
    }

    @GetMapping("/search")
    public List<QuizResponseDTO> searchQuiz(
            @RequestParam String title) {

        return quizService.searchQuiz(title)
                .stream()
                .map(quizMapper::toDTO)
                .toList();
    }

    @PutMapping("/{id}")
    public QuizResponseDTO updateQuiz(
            @PathVariable Long id,
            @Valid @RequestBody QuizUpdateDTO dto) {

        Quiz quiz = new Quiz();
        quiz.setTitle(dto.title());
        quiz.setDescription(dto.description());
        quiz.setDurationMinutes(dto.durationMinutes());
        quiz.setActive(dto.active());

        Quiz updatedQuiz = quizService.updateQuiz(id, quiz);

        return quizMapper.toDTO(updatedQuiz);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteQuiz(@PathVariable Long id) {

        quizService.deleteQuiz(id);
    }
}