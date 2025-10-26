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
    private Integer questionId;
    private String questionText;
    private String questionType;
    private Integer marks;
    private Integer selectedOptionId;
    private String selectedOptionText;
    private String textAnswer;
    private Boolean isCorrect;
    private Integer correctOptionId;
    private String correctOptionText;
    private List<OptionDetail> allOptions;
}
