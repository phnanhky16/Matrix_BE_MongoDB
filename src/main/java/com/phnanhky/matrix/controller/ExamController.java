package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.exam.ExamRequest;
import com.phnanhky.matrix.dto.exam.ExamResponse;
import com.phnanhky.matrix.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @GetMapping
    public ResponseEntity<List<ExamResponse>> getAllExams() {
        return ResponseEntity.ok(examService.getAllExams());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamResponse> getExamById(@PathVariable Integer id) {
        return examService.getExamById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ExamResponse>> getExamsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(examService.getExamsByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ExamResponse>> searchExamsByName(@RequestParam String name) {
        return ResponseEntity.ok(examService.searchExamsByName(name));
    }

    @PostMapping
    public ResponseEntity<ExamResponse> createExam(@RequestBody ExamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(examService.createExam(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExamResponse> updateExam(@PathVariable Integer id, @RequestBody ExamRequest request) {
        try {
            return ResponseEntity.ok(examService.updateExam(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExam(@PathVariable Integer id) {
        examService.deleteExam(id);
        return ResponseEntity.noContent().build();
    }
}
