package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.matrix.CreateMatrixWithQuestionsRequest;
import com.phnanhky.matrix.dto.matrix.MatrixRequest;
import com.phnanhky.matrix.dto.matrix.MatrixResponse;
import com.phnanhky.matrix.dto.matrix.MatrixWithQuestionsResponse;
import com.phnanhky.matrix.service.MatrixService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matrices")
@RequiredArgsConstructor
public class MatrixController {

    private final MatrixService matrixService;

    @GetMapping
    public ResponseEntity<List<MatrixResponse>> getAllMatrices() {
        return ResponseEntity.ok(matrixService.getAllMatrices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatrixResponse> getMatrixById(@PathVariable Integer id) {
        return matrixService.getMatrixById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<MatrixResponse>> getMatricesByExamId(@PathVariable Integer examId) {
        return ResponseEntity.ok(matrixService.getMatricesByExamId(examId));
    }

    @PostMapping
    public ResponseEntity<MatrixResponse> createMatrix(@RequestBody MatrixRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(matrixService.createMatrix(request));
    }

    @PostMapping("/with-questions")
    public ResponseEntity<MatrixWithQuestionsResponse> createMatrixWithQuestions(
            @RequestBody CreateMatrixWithQuestionsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(matrixService.createMatrixWithQuestions(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatrixResponse> updateMatrix(@PathVariable Integer id, @RequestBody MatrixRequest request) {
        try {
            return ResponseEntity.ok(matrixService.updateMatrix(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatrix(@PathVariable Integer id) {
        matrixService.deleteMatrix(id);
        return ResponseEntity.noContent().build();
    }
}
