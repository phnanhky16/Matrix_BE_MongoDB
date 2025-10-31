package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.level.LevelRequest;
import com.phnanhky.matrix.dto.level.LevelResponse;

import java.util.List;
import java.util.Optional;

public interface LevelService {
    List<LevelResponse> getAllLevels();
    Optional<LevelResponse> getLevelById(String id);
    Optional<LevelResponse> getLevelByName(String name);
    LevelResponse createLevel(LevelRequest request);
    LevelResponse updateLevel(String id, LevelRequest request);
    void deleteLevel(String id);
}
