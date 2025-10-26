package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.questiontype.QuestionTypeRequest;
import com.phnanhky.matrix.dto.questiontype.QuestionTypeResponse;
import com.phnanhky.matrix.service.QuestionTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/question-types")
@RequiredArgsConstructor
public class QuestionTypeController {

    private final QuestionTypeService questionTypeService;

    @GetMapping
    public ResponseEntity<List<QuestionTypeResponse>> getAllQuestionTypes() {
        return ResponseEntity.ok(questionTypeService.getAllQuestionTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionTypeResponse> getQuestionTypeById(@PathVariable Integer id) {
        return questionTypeService.getQuestionTypeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{typeName}")
    public ResponseEntity<QuestionTypeResponse> getQuestionTypeByName(@PathVariable String typeName) {
        return questionTypeService.getQuestionTypeByName(typeName)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<QuestionTypeResponse> createQuestionType(@RequestBody QuestionTypeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionTypeService.createQuestionType(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionTypeResponse> updateQuestionType(@PathVariable Integer id, @RequestBody QuestionTypeRequest request) {
        try {
            return ResponseEntity.ok(questionTypeService.updateQuestionType(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestionType(@PathVariable Integer id) {
        questionTypeService.deleteQuestionType(id);
        return ResponseEntity.noContent().build();
    }
}
