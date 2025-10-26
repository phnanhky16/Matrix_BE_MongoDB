package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.matrix.MatrixRequest;
import com.phnanhky.matrix.dto.matrix.MatrixResponse;
import com.phnanhky.matrix.entity.Matrix;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MatrixMapper {
    @Mapping(target = "examId", source = "exam.examId")
    @Mapping(target = "examName", source = "exam.examName")
    MatrixResponse toResponse(Matrix matrix);
    
    @Mapping(target = "exam.examId", source = "examId")
    @Mapping(target = "matrixId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Matrix toEntity(MatrixRequest request);
    
    @Mapping(target = "exam.examId", source = "examId")
    @Mapping(target = "matrixId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(MatrixRequest request, @MappingTarget Matrix matrix);
}
