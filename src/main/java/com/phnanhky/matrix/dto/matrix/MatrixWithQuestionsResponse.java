package com.phnanhky.matrix.dto.matrix;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatrixWithQuestionsResponse {
    private Integer matrixId;
    private String matrixName;
    private String description;
    private Integer totalQuestions;

    // Exam information
    private Integer examId;
    private String examName;
    private Integer durationMinutes;
    private Double totalMarks;
    private Double passingMarks;

    // Questions included
    private List<QuestionSummary> questions;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QuestionSummary {
        private Integer questionId;
        private String questionText;
        private String levelName;
        private String lessonTitle;
        private Double marks;
        private Integer questionOrder;
    }
}

