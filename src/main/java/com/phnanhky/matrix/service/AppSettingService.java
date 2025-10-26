package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.appsetting.AppSettingRequest;
import com.phnanhky.matrix.dto.appsetting.AppSettingResponse;

import java.util.List;
import java.util.Optional;

public interface AppSettingService {
    List<AppSettingResponse> getAllSettings();
    Optional<AppSettingResponse> getSettingById(Integer id);
    Optional<AppSettingResponse> getSettingByName(String name);
    AppSettingResponse createSetting(AppSettingRequest request);
    AppSettingResponse updateSetting(Integer id, AppSettingRequest request);
    void deleteSetting(Integer id);
}
