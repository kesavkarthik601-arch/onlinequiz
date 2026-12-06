package com.example.onlinequiz.service;

import com.example.onlinequiz.dto.QuizResultDTO;
import com.example.onlinequiz.entity.*;
import com.example.onlinequiz.repository.*;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class QuizAttemptService {

    private final QuizAttemptRepository attemptRepository;
    private final StudentAnswerRepository answerRepository;
    private final UserRepository userRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;

    public QuizAttempt startQuiz(Long userId, Long quizId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new RuntimeException("Quiz not found"));

        if (!Boolean.TRUE.equals(quiz.isActive())) {
            throw new RuntimeException("Quiz is not active");
        }

        QuizAttempt attempt = new QuizAttempt();

        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setStartedAt(LocalDateTime.now());
        attempt.setStatus(AttemptStatus.IN_PROGRESS);
        attempt.setTotalQuestions(
                Math.toIntExact(questionRepository.countByQuizId(quizId)));

        return attemptRepository.save(attempt);
    }

    @Transactional(readOnly = true)
    public List<QuizAttempt> getAttemptsByUser(Long userId) {

        return attemptRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<QuizAttempt> getAttemptsByQuiz(Long quizId) {

        return attemptRepository.findByQuizId(quizId);
    }

    @Transactional(readOnly = true)
    public List<QuizAttempt> getAttemptsByUserAndQuiz(
            Long userId, Long quizId) {

        return attemptRepository.findByUserIdAndQuizId(userId, quizId);
    }

    @Transactional
    public QuizResultDTO submitQuiz(
            Long attemptId,
            Long userId,
            Map<Long, String> submittedAnswers) {

        QuizAttempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() ->
                        new RuntimeException("Attempt not found"));

        if (!Objects.equals(attempt.getUser().getId(), userId)) {
            throw new RuntimeException("Unauthorized attempt");
        }

        if (attempt.getStatus() == AttemptStatus.SUBMITTED) {
            throw new RuntimeException("Quiz already submitted");
        }

        List<Question> questions =
                questionRepository.findByQuizId(attempt.getQuiz().getId());

        Map<Long, Question> questionMap = new HashMap<>();

        for (Question question : questions) {
            questionMap.put(question.getId(), question);
        }

        if (submittedAnswers != null) {
            for (Map.Entry<Long, String> entry : submittedAnswers.entrySet()) {

                if (!questionMap.containsKey(entry.getKey())) {
                    throw new RuntimeException(
                            "Invalid question ID: " + entry.getKey());
                }

                String selected = entry.getValue();

                if (selected == null ||
                        !selected.matches("[ABCD]")) {
                    throw new RuntimeException(
                            "Invalid answer for question: " + entry.getKey());
                }
            }
        }

        int correct = 0;
        int wrong = 0;
        int unanswered = 0;

        List<StudentAnswer> studentAnswers = new ArrayList<>();

        for (Question question : questions) {

            String selected = submittedAnswers == null
                    ? null
                    : submittedAnswers.get(question.getId());

            StudentAnswer answer = new StudentAnswer();

            answer.setAttempt(attempt);
            answer.setQuestion(question);
            answer.setSelectedAnswer(selected);

            if (selected == null) {

                answer.setCorrect(false);
                unanswered++;

            } else if (selected.equalsIgnoreCase(
                    question.getCorrectAnswer())) {

                answer.setCorrect(true);
                correct++;

            } else {

                answer.setCorrect(false);
                wrong++;
            }

            studentAnswers.add(answer);
        }

        int total = questions.size();

        double percentage = total == 0
                ? 0.0
                : (correct * 100.0) / total;

        attempt.setTotalQuestions(total);
        attempt.setCorrectAnswers(correct);
        attempt.setWrongAnswers(wrong);
        attempt.setUnanswered(unanswered);
        attempt.setPercentage(percentage);
        attempt.setSubmittedAt(LocalDateTime.now());
        attempt.setStatus(AttemptStatus.SUBMITTED);
        attempt.setAnswers(studentAnswers);

        attemptRepository.save(attempt);

        return new QuizResultDTO(
                total,
                correct,
                wrong,
                unanswered,
                percentage
        );
    }
}