package com.phnanhky.matrix.dto.questiontype;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionTypeResponse {
    private Integer questionTypeId;
    private String typeName;
    private String description;
    private LocalDateTime createdAt;
}
