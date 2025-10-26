package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.student.StudentRequest;
import com.phnanhky.matrix.dto.student.StudentResponse;
import com.phnanhky.matrix.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(target = "status", expression = "java(student.getStatus() != null ? student.getStatus().name() : null)")
    StudentResponse toResponse(Student student);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "studentId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Student toEntity(StudentRequest request);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "studentId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(StudentRequest request, @MappingTarget Student student);
    
    default Student.Status mapStatus(String status) {
        return status != null ? Student.Status.valueOf(status) : null;
    }
}
