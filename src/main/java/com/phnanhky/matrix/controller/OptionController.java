package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.option.OptionRequest;
import com.phnanhky.matrix.dto.option.OptionResponse;
import com.phnanhky.matrix.service.OptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/options")
@RequiredArgsConstructor
public class OptionController {

    private final OptionService optionService;

    @GetMapping
    public ResponseEntity<List<OptionResponse>> getAllOptions() {
        return ResponseEntity.ok(optionService.getAllOptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OptionResponse> getOptionById(@PathVariable Integer id) {
        return optionService.getOptionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OptionResponse> createOption(@RequestBody OptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(optionService.createOption(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OptionResponse> updateOption(@PathVariable Integer id, @RequestBody OptionRequest request) {
        try {
            return ResponseEntity.ok(optionService.updateOption(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOption(@PathVariable Integer id) {
        optionService.deleteOption(id);
        return ResponseEntity.noContent().build();
    }
}

