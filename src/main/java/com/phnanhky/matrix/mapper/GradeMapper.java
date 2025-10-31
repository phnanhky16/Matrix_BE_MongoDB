package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.grade.GradeRequest;
import com.phnanhky.matrix.dto.grade.GradeResponse;
import com.phnanhky.matrix.entity.Grade;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GradeMapper {
    // Note: subjectName will be set manually in service layer
    @Mapping(target = "subjectName", ignore = true)
    GradeResponse toResponse(Grade grade);
    
    @Mapping(target = "gradeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Grade toEntity(GradeRequest request);
    
    @Mapping(target = "gradeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(GradeRequest request, @MappingTarget Grade grade);
}
