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
    private Integer answerId;
    private Integer sessionId;
    private Integer questionId;
    private String questionText;
    private Integer selectedOptionId;
    private String selectedOptionText;
    private String textAnswer;
    private Boolean isCorrect;
    private LocalDateTime answeredAt;
}
