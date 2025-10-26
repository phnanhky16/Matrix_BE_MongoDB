package com.phnanhky.matrix.dto.option;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptionResponse {
    private Integer optionId;
    private String optionText;
    private Boolean isCorrect;
    private Integer optionOrder;
    private String questionText;
    private LocalDateTime createdAt;
}
