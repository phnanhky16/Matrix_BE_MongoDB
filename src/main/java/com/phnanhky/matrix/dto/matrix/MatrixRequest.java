package com.phnanhky.matrix.dto.matrix;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatrixRequest {
    private String examId;
    private String matrixName;
    private String description;
    private Integer totalQuestions;
}
