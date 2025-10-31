package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;
import com.phnanhky.matrix.entity.Question;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    
    // Note: lessonTitle, questionTypeName, levelName will be set manually in service layer
    @Mapping(target = "lessonTitle", ignore = true)
    @Mapping(target = "questionTypeName", ignore = true)
    @Mapping(target = "levelName", ignore = true)
    @Mapping(target = "questionContext", ignore = true)
    QuestionResponse toResponse(Question question);
    
    @Mapping(target = "questionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Question toEntity(QuestionRequest request);
    
    @Mapping(target = "questionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(QuestionRequest request, @MappingTarget Question question);
}
