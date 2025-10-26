package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.subject.SubjectRequest;
import com.phnanhky.matrix.dto.subject.SubjectResponse;
import com.phnanhky.matrix.entity.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    SubjectResponse toResponse(Subject subject);
    
    @Mapping(target = "subjectId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Subject toEntity(SubjectRequest request);
    
    @Mapping(target = "subjectId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(SubjectRequest request, @MappingTarget Subject subject);
}
