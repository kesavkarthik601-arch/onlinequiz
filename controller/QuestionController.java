package com.example.onlinequiz.controller;

import com.example.onlinequiz.dto.QuestionAdminResponseDTO;
import com.example.onlinequiz.dto.QuestionCreateDTO;
import com.example.onlinequiz.dto.QuestionStudentDTO;
import com.example.onlinequiz.entity.Question;
import com.example.onlinequiz.entity.Quiz;
import com.example.onlinequiz.mapper.QuestionMapper;
import com.example.onlinequiz.service.QuestionService;
import com.example.onlinequiz.service.QuizService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes/{quizId}/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;
    private final QuizService quizService;
    private final QuestionMapper questionMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionAdminResponseDTO addQuestion(
            @PathVariable Long quizId,
            @Valid @RequestBody QuestionCreateDTO dto) {

        Quiz quiz = quizService.getQuizById(quizId);

        Question question = questionMapper.toEntity(dto, quiz);

        Question savedQuestion =
                questionService.addQuestion(quizId, question);

        return questionMapper.toAdminDTO(savedQuestion);
    }

    // Student endpoint: does not expose correct answers.
    @GetMapping("/student")
    public List<QuestionStudentDTO> getQuestionsForStudent(
            @PathVariable Long quizId) {

        return questionService.getQuestionsForStudent(quizId)
                .stream()
                .map(questionMapper::toStudentDTO)
                .toList();
    }

    // Admin endpoint: includes correct answers.
    @GetMapping("/admin")
    public List<QuestionAdminResponseDTO> getQuestionsForAdmin(
            @PathVariable Long quizId) {

        return questionService.getQuestionsForAdmin(quizId)
                .stream()
                .map(questionMapper::toAdminDTO)
                .toList();
    }

    @DeleteMapping("/{questionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteQuestion(
            @PathVariable Long quizId,
            @PathVariable Long questionId) {

        questionService.deleteQuestion(questionId);
    }
}