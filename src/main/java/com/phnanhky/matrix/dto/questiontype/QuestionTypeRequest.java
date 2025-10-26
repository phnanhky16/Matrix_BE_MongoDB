package com.phnanhky.matrix.dto.questiontype;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionTypeRequest {
    private String typeName;
    private String description;
}
