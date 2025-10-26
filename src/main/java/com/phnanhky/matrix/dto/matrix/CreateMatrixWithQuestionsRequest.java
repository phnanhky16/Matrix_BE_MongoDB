package com.phnanhky.matrix.dto.matrix;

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
public class CreateMatrixWithQuestionsRequest {
    // Exam information
    private String examName;
    private String examDescription;
    private Integer durationMinutes;
    private Double passingMarks;
    private LocalDateTime examDate;

    // Matrix information
    private String matrixName;
    private String matrixDescription;

    // Question selection criteria
    private List<Integer> lessonIds;  // List of lesson IDs to include
    private List<Integer> levelIds;   // List of difficulty level IDs to include
    private Integer questionsPerLesson; // How many questions per lesson (optional)

    // Optional: specific distribution by level
    private Integer easyQuestions;    // Number of "Nhận biết" questions
    private Integer mediumQuestions;  // Number of "Thông hiểu" questions
    private Integer hardQuestions;    // Number of "Vận dụng" questions
}

