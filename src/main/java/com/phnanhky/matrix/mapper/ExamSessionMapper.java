package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.ExamSessionResponse;
import com.phnanhky.matrix.entity.ExamSession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExamSessionMapper {
    
    @Mapping(target = "studentId", ignore = true)
    @Mapping(target = "examId", ignore = true)
    @Mapping(target = "examName", ignore = true)
    @Mapping(target = "matrixId", ignore = true)
    @Mapping(target = "matrixName", ignore = true)
    @Mapping(target = "duration", ignore = true)
    @Mapping(target = "totalQuestions", ignore = true)
    @Mapping(target = "status", expression = "java(examSession.getStatus() != null ? examSession.getStatus().name() : null)")
    ExamSessionResponse toResponse(ExamSession examSession);
}
