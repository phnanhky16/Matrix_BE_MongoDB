package com.phnanhky.matrix.dto.grade;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeRequest {
    private Integer subjectId;
    private String gradeLevel;
    private String gradeName;
    private String description;
}
