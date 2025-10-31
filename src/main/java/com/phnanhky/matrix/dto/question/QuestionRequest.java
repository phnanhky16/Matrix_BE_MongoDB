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
    private String lessonId;
    private String questionTypeId;
    private String levelId;
    private String questionText;
    private String correctAnswer;
    private Double marks;
    private String explanation;
}
