package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.exam.ExamRequest;
import com.phnanhky.matrix.dto.exam.ExamResponse;
import com.phnanhky.matrix.entity.Exam;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ExamMapper {
    @Mapping(target = "status", expression = "java(exam.getStatus() != null ? exam.getStatus().name() : null)")
    ExamResponse toResponse(Exam exam);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "examId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Exam toEntity(ExamRequest request);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "examId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(ExamRequest request, @MappingTarget Exam exam);
    
    default Exam.ExamStatus mapStatus(String status) {
        return status != null ? Exam.ExamStatus.valueOf(status) : null;
    }
}
