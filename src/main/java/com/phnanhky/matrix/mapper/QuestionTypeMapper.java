package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.questiontype.QuestionTypeRequest;
import com.phnanhky.matrix.dto.questiontype.QuestionTypeResponse;
import com.phnanhky.matrix.entity.QuestionType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface QuestionTypeMapper {
    QuestionTypeResponse toResponse(QuestionType questionType);
    
    @Mapping(target = "questionTypeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    QuestionType toEntity(QuestionTypeRequest request);
    
    @Mapping(target = "questionTypeId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(QuestionTypeRequest request, @MappingTarget QuestionType questionType);
}
