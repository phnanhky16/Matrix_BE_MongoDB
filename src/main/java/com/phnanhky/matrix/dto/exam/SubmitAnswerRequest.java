package com.phnanhky.matrix.dto.exam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitAnswerRequest {
    private Integer sessionId;
    private Integer questionId;
    private Integer selectedOptionId; // For multiple choice
    private String textAnswer; // For essay/fill-in-blank
}
