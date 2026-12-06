
package com.example.onlinequiz.dto;

public record QuestionAdminResponseDTO(

    Long id,
    String questionText,
    String optionA,
    String optionB,
    String optionC,
    String optionD,
    String correctAnswer

) {
}
