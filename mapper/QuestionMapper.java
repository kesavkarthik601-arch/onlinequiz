package com.example.onlinequiz.mapper;

import org.springframework.stereotype.Component;

import com.example.onlinequiz.entity.Question;
import com.example.onlinequiz.entity.Quiz;

import com.example.onlinequiz.dto.QuestionCreateDTO;
import com.example.onlinequiz.dto.QuestionAdminResponseDTO;
import com.example.onlinequiz.dto.QuestionStudentDTO;

@Component
public class QuestionMapper {

    public Question toEntity(
            QuestionCreateDTO dto, Quiz quiz) {

        Question question = new Question();

        question.setQuestionText(dto.questionText());
        question.setOptionA(dto.optionA());
        question.setOptionB(dto.optionB());
        question.setOptionC(dto.optionC());
        question.setOptionD(dto.optionD());
        question.setCorrectAnswer(dto.correctAnswer());
        question.setQuiz(quiz);

        return question;
    }

    public QuestionAdminResponseDTO toAdminDTO(
            Question question) {

        return new QuestionAdminResponseDTO(
                question.getId(),
                question.getQuestionText(),
                question.getOptionA(),
                question.getOptionB(),
                question.getOptionC(),
                question.getOptionD(),
                question.getCorrectAnswer()
        );
    }

    public QuestionStudentDTO toStudentDTO(
            Question question) {

        return new QuestionStudentDTO(
                question.getId(),
                question.getQuestionText(),
                question.getOptionA(),
                question.getOptionB(),
                question.getOptionC(),
                question.getOptionD()
        );
    }
}