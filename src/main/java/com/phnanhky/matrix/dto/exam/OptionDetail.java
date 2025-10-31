package com.phnanhky.matrix.dto.exam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionDetail {
    private String optionId;
    private String optionText;
    private Boolean isCorrect;
    private Integer optionOrder;
}
