package com.phnanhky.matrix.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "matrix_questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatrixQuestion {

    @Id
    private String id;

    private String matrixId;    // Reference to Matrix
    private String questionId;  // Reference to Question

    private Integer questionOrder;
    private Double marksAllocated;

    @CreatedDate
    private LocalDateTime createdAt;
}
