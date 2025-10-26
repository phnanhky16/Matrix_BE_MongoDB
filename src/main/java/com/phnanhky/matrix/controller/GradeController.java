package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.grade.GradeRequest;
import com.phnanhky.matrix.dto.grade.GradeResponse;
import com.phnanhky.matrix.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @GetMapping
    public ResponseEntity<List<GradeResponse>> getAllGrades() {
        return ResponseEntity.ok(gradeService.getAllGrades());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GradeResponse> getGradeById(@PathVariable Integer id) {
        return gradeService.getGradeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<GradeResponse>> getGradesBySubjectId(@PathVariable Integer subjectId) {
        return ResponseEntity.ok(gradeService.getGradesBySubjectId(subjectId));
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<List<GradeResponse>> getGradesByLevel(@PathVariable String level) {
        return ResponseEntity.ok(gradeService.getGradesByLevel(level));
    }

    @PostMapping
    public ResponseEntity<GradeResponse> createGrade(@RequestBody GradeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(gradeService.createGrade(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GradeResponse> updateGrade(@PathVariable Integer id, @RequestBody GradeRequest request) {
        try {
            return ResponseEntity.ok(gradeService.updateGrade(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(@PathVariable Integer id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }
}
