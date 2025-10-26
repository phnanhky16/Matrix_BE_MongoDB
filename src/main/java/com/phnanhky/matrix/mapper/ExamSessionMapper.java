package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.ExamSessionResponse;
import com.phnanhky.matrix.entity.ExamSession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExamSessionMapper {
    
    @Mapping(source = "student.studentId", target = "studentId")
    @Mapping(source = "exam.examId", target = "examId")
    @Mapping(source = "exam.examName", target = "examName")
    @Mapping(source = "matrix.matrixId", target = "matrixId")
    @Mapping(source = "matrix.matrixName", target = "matrixName")
    @Mapping(source = "exam.durationMinutes", target = "duration")
    @Mapping(target = "totalQuestions", ignore = true)
    @Mapping(target = "status", expression = "java(examSession.getStatus() != null ? examSession.getStatus().name() : null)")
    ExamSessionResponse toResponse(ExamSession examSession);
}
