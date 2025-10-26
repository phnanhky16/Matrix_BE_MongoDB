package com.phnanhky.matrix.dto.subject;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectResponse {
    private Integer subjectId;
    private String subjectName;
    private String subjectCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
