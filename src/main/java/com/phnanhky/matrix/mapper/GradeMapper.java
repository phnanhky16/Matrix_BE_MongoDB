package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.grade.GradeRequest;
import com.phnanhky.matrix.dto.grade.GradeResponse;
import com.phnanhky.matrix.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GradeMapper {
    @Mapping(target = "subjectId", source = "subject.subjectId")
    @Mapping(target = "subjectName", source = "subject.subjectName")
    GradeResponse toResponse(Grade grade);
    
    @Mapping(target = "subject.subjectId", source = "subjectId")
    @Mapping(target = "gradeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    Grade toEntity(GradeRequest request);
    
    @Mapping(target = "subject.subjectId", source = "subjectId")
    @Mapping(target = "gradeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    void updateEntityFromRequest(GradeRequest request, @MappingTarget Grade grade);
}
