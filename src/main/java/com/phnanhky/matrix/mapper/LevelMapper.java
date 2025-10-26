package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.level.LevelRequest;
import com.phnanhky.matrix.dto.level.LevelResponse;
import com.phnanhky.matrix.entity.Level;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LevelMapper {
    LevelResponse toResponse(Level level);
    
    @Mapping(target = "levelId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Level toEntity(LevelRequest request);
    
    @Mapping(target = "levelId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(LevelRequest request, @MappingTarget Level level);
}
