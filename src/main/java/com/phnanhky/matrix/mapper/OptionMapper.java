package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.option.OptionRequest;
import com.phnanhky.matrix.dto.option.OptionResponse;
import com.phnanhky.matrix.entity.Options;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OptionMapper {
    @Mapping(target = "questionText", ignore = true)
    OptionResponse toResponse(Options options);
    
    @Mapping(target = "optionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "questionId", ignore = true)
    Options toEntity(OptionRequest request);
    
    @Mapping(target = "optionId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "questionId", ignore = true)
    void updateEntityFromRequest(OptionRequest request, @MappingTarget Options options);
}
