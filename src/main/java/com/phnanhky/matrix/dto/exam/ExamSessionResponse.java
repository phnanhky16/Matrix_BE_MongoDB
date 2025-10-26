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
public class ExamSessionResponse {
    private Integer sessionId;
    private Integer studentId;
    private Integer examId;
    private String examName;
    private Integer matrixId;
    private String matrixName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private Integer timeSpent;
    private Integer duration; // Exam duration in minutes
    private Integer totalQuestions;
}
