package com.phnanhky.matrix.dto.lesson;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonResponse {
    private Integer lessonId;
    private Integer gradeId;
    private String gradeName;
    private String lessonTitle;
    private String lessonContent;
    private Integer lessonOrder;
    private String learningObjectives;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
