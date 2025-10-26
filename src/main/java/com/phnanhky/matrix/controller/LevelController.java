package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.level.LevelRequest;
import com.phnanhky.matrix.dto.level.LevelResponse;
import com.phnanhky.matrix.service.LevelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/levels")
@RequiredArgsConstructor
public class LevelController {

    private final LevelService levelService;

    @GetMapping
    public ResponseEntity<List<LevelResponse>> getAllLevels() {
        return ResponseEntity.ok(levelService.getAllLevels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LevelResponse> getLevelById(@PathVariable Integer id) {
        return levelService.getLevelById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<LevelResponse> getLevelByName(@PathVariable String name) {
        return levelService.getLevelByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<LevelResponse> createLevel(@RequestBody LevelRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(levelService.createLevel(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LevelResponse> updateLevel(@PathVariable Integer id, @RequestBody LevelRequest request) {
        try {
            return ResponseEntity.ok(levelService.updateLevel(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLevel(@PathVariable Integer id) {
        levelService.deleteLevel(id);
        return ResponseEntity.noContent().build();
    }
}
