package com.phnanhky.matrix.dto.lesson;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonRequest {
    private Integer gradeId;
    private String lessonTitle;
    private String lessonContent;
    private Integer lessonOrder;
    private String learningObjectives;
}
