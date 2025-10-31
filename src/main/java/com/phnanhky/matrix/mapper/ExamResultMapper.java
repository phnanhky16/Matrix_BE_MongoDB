package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;
import com.phnanhky.matrix.entity.ExamResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExamResultMapper {
    
    @Mapping(target = "sessionId", ignore = true)
    @Mapping(target = "studentId", ignore = true)
    @Mapping(target = "studentName", ignore = true)
    @Mapping(target = "examId", ignore = true)
    @Mapping(target = "examName", ignore = true)
    @Mapping(target = "timeSpent", ignore = true)
    @Mapping(source = "createdAt", target = "completedAt")
    @Mapping(target = "questionResults", ignore = true)
    ExamResultResponse toResponse(ExamResult examResult);
}
