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

@Document(collection = "options")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Options {
    @Id
    private String optionId;

    private String questionId;  // Reference to Question

    private String optionText;
    private Boolean isCorrect;
    private Integer optionOrder;

    @CreatedDate
    private LocalDateTime createdAt;
}
