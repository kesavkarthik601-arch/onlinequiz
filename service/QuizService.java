package com.example.onlinequiz.service;

import com.example.onlinequiz.entity.Quiz;
import com.example.onlinequiz.repository.QuizRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;

    public Quiz createQuiz(Quiz quiz) {

        return quizRepository.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {

        return quizRepository.findAll();
    }

    public List<Quiz> getActiveQuizzes() {

        return quizRepository.findByActiveTrue();
    }

    public Quiz getQuizById(Long id) {

        return quizRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Quiz not found"));
    }

    public List<Quiz> searchQuiz(String title) {

        return quizRepository.findByTitleContainingIgnoreCase(title);
    }

    public Quiz updateQuiz(Long id, Quiz updatedQuiz) {

        Quiz existingQuiz = getQuizById(id);

        existingQuiz.setTitle(updatedQuiz.getTitle());
        existingQuiz.setDescription(updatedQuiz.getDescription());
        existingQuiz.setDurationMinutes(updatedQuiz.getDurationMinutes());
        existingQuiz.setActive(updatedQuiz.isActive());

        return quizRepository.save(existingQuiz);
    }

    public void deleteQuiz(Long id) {

        Quiz quiz = getQuizById(id);

        quizRepository.delete(quiz);
    }
}