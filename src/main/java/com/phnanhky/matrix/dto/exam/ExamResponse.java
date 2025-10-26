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
public class ExamResponse {
    private Integer examId;
    private String examName;
    private String description;
    private Integer durationMinutes;
    private Double totalMarks;
    private Double passingMarks;
    private LocalDateTime examDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
