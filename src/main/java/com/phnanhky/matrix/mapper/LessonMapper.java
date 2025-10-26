package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.lesson.LessonRequest;
import com.phnanhky.matrix.dto.lesson.LessonResponse;
import com.phnanhky.matrix.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LessonMapper {
    @Mapping(target = "gradeId", source = "grade.gradeId")
    @Mapping(target = "gradeName", source = "grade.gradeName")
    LessonResponse toResponse(Lesson lesson);
    
    @Mapping(target = "grade.gradeId", source = "gradeId")
    @Mapping(target = "lessonId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "questions", ignore = true)
    Lesson toEntity(LessonRequest request);
    
    @Mapping(target = "grade.gradeId", source = "gradeId")
    @Mapping(target = "lessonId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "questions", ignore = true)
    void updateEntityFromRequest(LessonRequest request, @MappingTarget Lesson lesson);
}
