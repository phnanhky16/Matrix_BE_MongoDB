package com.phnanhky.matrix.dto.grade;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeResponse {
    private String gradeId;
    private String subjectId;
    private String subjectName;
    private String gradeLevel;
    private String gradeName;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
