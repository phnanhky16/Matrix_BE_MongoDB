package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.appsetting.AppSettingRequest;
import com.phnanhky.matrix.dto.appsetting.AppSettingResponse;
import com.phnanhky.matrix.service.AppSettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/app-settings")
@RequiredArgsConstructor
public class AppSettingController {

    private final AppSettingService appSettingService;

    @GetMapping
    public ResponseEntity<List<AppSettingResponse>> getAllSettings() {
        return ResponseEntity.ok(appSettingService.getAllSettings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppSettingResponse> getSettingById(@PathVariable Integer id) {
        return appSettingService.getSettingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<AppSettingResponse> getSettingByName(@PathVariable String name) {
        return appSettingService.getSettingByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AppSettingResponse> createSetting(@RequestBody AppSettingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appSettingService.createSetting(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppSettingResponse> updateSetting(@PathVariable Integer id, @RequestBody AppSettingRequest request) {
        try {
            return ResponseEntity.ok(appSettingService.updateSetting(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSetting(@PathVariable Integer id) {
        appSettingService.deleteSetting(id);
        return ResponseEntity.noContent().build();
    }
}
