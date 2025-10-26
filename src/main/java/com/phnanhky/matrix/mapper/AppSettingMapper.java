package com.phnanhky.matrix.mapper;

import com.phnanhky.matrix.dto.appsetting.AppSettingRequest;
import com.phnanhky.matrix.dto.appsetting.AppSettingResponse;
import com.phnanhky.matrix.entity.AppSetting;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AppSettingMapper {
    AppSettingResponse toResponse(AppSetting appSetting);
    
    @Mapping(target = "settingId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    AppSetting toEntity(AppSettingRequest request);
    
    @Mapping(target = "settingId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(AppSettingRequest request, @MappingTarget AppSetting appSetting);
}
