package com.phnanhky.matrix.dto.question;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequest {
    private Integer lessonId;
    private Integer questionTypeId;
    private Integer levelId;
    private String questionText;
    private String correctAnswer;
    private Double marks;
    private String explanation;
}
