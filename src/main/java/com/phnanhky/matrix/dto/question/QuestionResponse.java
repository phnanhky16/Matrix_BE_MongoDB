package com.phnanhky.matrix.dto.question;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponse {
    private String questionId;
    private String lessonId;
    private String lessonTitle;
    private String questionTypeId;
    private String questionTypeName;
    private String levelId;
    private String levelName;
    private String questionText;
    private String correctAnswer;
    private Double marks;
    private String explanation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    // A short, computed context string that can be displayed in Option responses
    private String questionContext;
}
