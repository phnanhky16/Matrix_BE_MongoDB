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

@Document(collection = "exam_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamSession {

    @Id
    private String sessionId;

    private String studentId;  // Reference to Student
    private String examId;     // Reference to Exam
    private String matrixId;   // Reference to Matrix

    @CreatedDate
    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private SessionStatus status;

    private Integer timeSpent; // in seconds

    public enum SessionStatus {
        IN_PROGRESS,
        COMPLETED,
        SUBMITTED
    }
}
