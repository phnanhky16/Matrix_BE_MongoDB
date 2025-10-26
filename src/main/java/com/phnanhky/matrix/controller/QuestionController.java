package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;
import com.phnanhky.matrix.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionResponse> getQuestionById(@PathVariable Integer id) {
        return questionService.getQuestionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByLessonId(@PathVariable Integer lessonId) {
        return ResponseEntity.ok(questionService.getQuestionsByLessonId(lessonId));
    }

    @GetMapping("/level/{levelId}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByLevelId(@PathVariable Integer levelId) {
        return ResponseEntity.ok(questionService.getQuestionsByLevelId(levelId));
    }

    @GetMapping("/type/{questionTypeId}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByQuestionTypeId(@PathVariable Integer questionTypeId) {
        return ResponseEntity.ok(questionService.getQuestionsByQuestionTypeId(questionTypeId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<QuestionResponse>> searchQuestionsByText(@RequestParam String text) {
        return ResponseEntity.ok(questionService.searchQuestionsByText(text));
    }

    @PostMapping
    public ResponseEntity<QuestionResponse> createQuestion(@RequestBody QuestionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createQuestion(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionResponse> updateQuestion(@PathVariable Integer id, @RequestBody QuestionRequest request) {
        try {
            return ResponseEntity.ok(questionService.updateQuestion(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Integer id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
