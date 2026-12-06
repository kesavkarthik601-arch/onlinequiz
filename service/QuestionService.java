package com.example.onlinequiz.service;

import com.example.onlinequiz.entity.Question;
import com.example.onlinequiz.entity.Quiz;
import com.example.onlinequiz.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizService quizService;

    public Question addQuestion(Long quizId, Question question) {

        Quiz quiz = quizService.getQuizById(quizId);

        question.setQuiz(quiz);

        return questionRepository.save(question);
    }

    public List<Question> getQuestionsForStudent(Long quizId) {

        return questionRepository.findByQuizId(quizId);
    }

    public List<Question> getQuestionsForAdmin(Long quizId) {

        return questionRepository.findByQuizId(quizId);
    }

    public Question getQuestionById(Long id) {

        return questionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Question not found"));
    }

    public long countQuestions(Long quizId) {

        return questionRepository.countByQuizId(quizId);
    }

    public void deleteQuestion(Long questionId) {

        Question question = getQuestionById(questionId);

        questionRepository.delete(question);
    }
}