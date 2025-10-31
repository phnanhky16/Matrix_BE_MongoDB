package com.phnanhky.matrix.dto.exam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentAnswerResponse {
    private String answerId;
    private String sessionId;
    private String questionId;
    private String questionText;
    private String selectedOptionId;
    private String selectedOptionText;
    private String textAnswer;
    private Boolean isCorrect;
    private LocalDateTime answeredAt;
}
