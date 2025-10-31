package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.lesson.LessonRequest;
import com.phnanhky.matrix.dto.lesson.LessonResponse;
import com.phnanhky.matrix.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LessonMapper {
    @Mapping(target = "gradeName", ignore = true)
    
    LessonResponse toResponse(Lesson lesson);
    
    
    @Mapping(target = "lessonId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    
    Lesson toEntity(LessonRequest request);
    
    
    @Mapping(target = "lessonId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    
    void updateEntityFromRequest(LessonRequest request, @MappingTarget Lesson lesson);
}
