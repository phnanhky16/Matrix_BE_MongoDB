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

@Document(collection = "teacher_matrices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherMatrix {

    @Id
    private String id;

    private String teacherId;  // Reference to Teacher
    private String matrixId;   // Reference to Matrix

    private Role role;

    @CreatedDate
    private LocalDateTime assignedDate;

    private LocalDateTime createdAt;

    public enum Role {
        CREATOR, REVIEWER
    }
}
