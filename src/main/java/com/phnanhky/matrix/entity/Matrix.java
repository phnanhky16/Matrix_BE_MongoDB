package com.phnanhky.matrix.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "matrices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Matrix {

    @Id
    private String matrixId;

    private String examId;  // Reference to Exam

    private String matrixName;
    private String description;
    private Integer totalQuestions;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
