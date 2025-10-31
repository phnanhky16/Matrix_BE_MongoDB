package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.StudentAnswerResponse;
import com.phnanhky.matrix.entity.StudentAnswer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentAnswerMapper {
    
    @Mapping(target = "sessionId", ignore = true)
    @Mapping(target = "questionId", ignore = true)
    @Mapping(target = "questionText", ignore = true)
    @Mapping(target = "selectedOptionId", ignore = true)
    @Mapping(target = "selectedOptionText", ignore = true)
    StudentAnswerResponse toResponse(StudentAnswer studentAnswer);
}
