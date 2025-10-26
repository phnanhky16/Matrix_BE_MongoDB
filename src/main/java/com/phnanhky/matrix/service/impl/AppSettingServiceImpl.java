package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.appsetting.AppSettingRequest;
import com.phnanhky.matrix.dto.appsetting.AppSettingResponse;
import com.phnanhky.matrix.entity.AppSetting;
import com.phnanhky.matrix.mapper.AppSettingMapper;
import com.phnanhky.matrix.repository.AppSettingRepository;
import com.phnanhky.matrix.service.AppSettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppSettingServiceImpl implements AppSettingService {

    private final AppSettingRepository appSettingRepository;
    private final AppSettingMapper appSettingMapper;

    @Override
    public List<AppSettingResponse> getAllSettings() {
        return appSettingRepository.findAll().stream()
                .map(appSettingMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AppSettingResponse> getSettingById(Integer id) {
        return appSettingRepository.findById(id)
                .map(appSettingMapper::toResponse);
    }

    @Override
    public Optional<AppSettingResponse> getSettingByName(String name) {
        return appSettingRepository.findBySettingName(name)
                .map(appSettingMapper::toResponse);
    }

    @Override
    public AppSettingResponse createSetting(AppSettingRequest request) {
        AppSetting appSetting = appSettingMapper.toEntity(request);
        AppSetting saved = appSettingRepository.save(appSetting);
        return appSettingMapper.toResponse(saved);
    }

    @Override
    public AppSettingResponse updateSetting(Integer id, AppSettingRequest request) {
        return appSettingRepository.findById(id)
                .map(existing -> {
                    appSettingMapper.updateEntityFromRequest(request, existing);
                    AppSetting saved = appSettingRepository.save(existing);
                    return appSettingMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("AppSetting not found with id: " + id));
    }

    @Override
    public void deleteSetting(Integer id) {
        appSettingRepository.deleteById(id);
    }
}
