package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.level.LevelRequest;
import com.phnanhky.matrix.dto.level.LevelResponse;
import com.phnanhky.matrix.entity.Level;
import com.phnanhky.matrix.mapper.LevelMapper;
import com.phnanhky.matrix.repository.LevelRepository;
import com.phnanhky.matrix.service.LevelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LevelServiceImpl implements LevelService {

    private final LevelRepository levelRepository;
    private final LevelMapper levelMapper;

    @Override
    public List<LevelResponse> getAllLevels() {
        return levelRepository.findAll().stream()
                .map(levelMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LevelResponse> getLevelById(Integer id) {
        return levelRepository.findById(id)
                .map(levelMapper::toResponse);
    }

    @Override
    public Optional<LevelResponse> getLevelByName(String name) {
        return levelRepository.findByLevelName(name)
                .map(levelMapper::toResponse);
    }

    @Override
    public LevelResponse createLevel(LevelRequest request) {
        Level level = levelMapper.toEntity(request);
        Level saved = levelRepository.save(level);
        return levelMapper.toResponse(saved);
    }

    @Override
    public LevelResponse updateLevel(Integer id, LevelRequest request) {
        return levelRepository.findById(id)
                .map(existing -> {
                    levelMapper.updateEntityFromRequest(request, existing);
                    Level saved = levelRepository.save(existing);
                    return levelMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Level not found with id: " + id));
    }

    @Override
    public void deleteLevel(Integer id) {
        levelRepository.deleteById(id);
    }
}
