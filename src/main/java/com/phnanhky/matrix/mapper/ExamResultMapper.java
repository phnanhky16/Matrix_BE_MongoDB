package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;
import com.phnanhky.matrix.entity.ExamResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExamResultMapper {
    
    @Mapping(source = "examSession.sessionId", target = "sessionId")
    @Mapping(source = "student.studentId", target = "studentId")
    @Mapping(target = "studentName", expression = "java(examResult.getStudent().getFirstName() + \" \" + examResult.getStudent().getLastName())")
    @Mapping(source = "exam.examId", target = "examId")
    @Mapping(source = "exam.examName", target = "examName")
    @Mapping(source = "examSession.timeSpent", target = "timeSpent")
    @Mapping(source = "createdAt", target = "completedAt")
    @Mapping(target = "questionResults", ignore = true)
    ExamResultResponse toResponse(ExamResult examResult);
}
