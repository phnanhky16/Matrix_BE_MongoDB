package com.phnanhky.matrix.dto.exam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResultDetail {
    private String questionId;
    private String questionText;
    private String questionType;
    private Integer marks;
    private String selectedOptionId;
    private String selectedOptionText;
    private String textAnswer;
    private Boolean isCorrect;
    private String correctOptionId;
    private String correctOptionText;
    private List<OptionDetail> allOptions;
}
