package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.StudentAnswerResponse;
import com.phnanhky.matrix.entity.StudentAnswer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentAnswerMapper {
    
    @Mapping(source = "examSession.sessionId", target = "sessionId")
    @Mapping(source = "question.questionId", target = "questionId")
    @Mapping(source = "question.questionText", target = "questionText")
    @Mapping(source = "selectedOption.optionId", target = "selectedOptionId")
    @Mapping(source = "selectedOption.optionText", target = "selectedOptionText")
    StudentAnswerResponse toResponse(StudentAnswer studentAnswer);
}
