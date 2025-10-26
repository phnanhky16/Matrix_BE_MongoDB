package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.teacher.TeacherRequest;
import com.phnanhky.matrix.dto.teacher.TeacherResponse;
import com.phnanhky.matrix.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    @Mapping(target = "status", expression = "java(teacher.getStatus() != null ? teacher.getStatus().name() : null)")
    TeacherResponse toResponse(Teacher teacher);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "teacherId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Teacher toEntity(TeacherRequest request);
    
    @Mapping(target = "status", expression = "java(mapStatus(request.getStatus()))")
    @Mapping(target = "teacherId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(TeacherRequest request, @MappingTarget Teacher teacher);
    
    default Teacher.TeacherStatus mapStatus(String status) {
        return status != null ? Teacher.TeacherStatus.valueOf(status) : null;
    }
}
