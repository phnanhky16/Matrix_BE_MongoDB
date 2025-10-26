package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;
import com.phnanhky.matrix.service.ExamResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam-results")
@RequiredArgsConstructor
public class ExamResultController {

    private final ExamResultService examResultService;

    @GetMapping("/my-results")
    public ResponseEntity<List<ExamResultResponse>> getMyResults(Authentication authentication) {
        String studentEmail = authentication.getName();
        List<ExamResultResponse> responses = examResultService.getMyResults(studentEmail);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{resultId}")
    public ResponseEntity<ExamResultResponse> getResultById(
            @PathVariable Integer resultId,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamResultResponse response = examResultService.getResultById(resultId, studentEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<ExamResultResponse> getResultBySessionId(
            @PathVariable Integer sessionId,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamResultResponse response = examResultService.getResultBySessionId(sessionId, studentEmail);
        return ResponseEntity.ok(response);
    }
}
