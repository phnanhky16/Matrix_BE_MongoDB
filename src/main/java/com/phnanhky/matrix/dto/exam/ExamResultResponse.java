package com.phnanhky.matrix.dto.exam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamResultResponse {
    private Integer resultId;
    private Integer sessionId;
    private Integer studentId;
    private String studentName;
    private Integer examId;
    private String examName;
    private Double score;
    private Double percentage;
    private Integer totalQuestions;
    private Integer correctAnswers;
    private Integer wrongAnswers;
    private Integer unansweredQuestions;
    private Boolean passed;
    private String feedback;
    private Integer timeSpent;
    private LocalDateTime completedAt;
    private List<QuestionResultDetail> questionResults;
}
