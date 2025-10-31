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

@Document(collection = "student_answers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAnswer {

    @Id
    private String answerId;

    private String sessionId;        // Reference to ExamSession
    private String questionId;       // Reference to Question
    private String selectedOptionId; // Reference to Options

    private String textAnswer; // For essay, fill-in-blank questions

    private Boolean isCorrect;

    @CreatedDate
    private LocalDateTime answeredAt;
}
