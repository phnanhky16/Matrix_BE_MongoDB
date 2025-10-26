package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.exam.ExamSessionResponse;
import com.phnanhky.matrix.dto.exam.StartExamRequest;
import com.phnanhky.matrix.dto.exam.StudentAnswerResponse;
import com.phnanhky.matrix.dto.exam.SubmitAnswerRequest;
import com.phnanhky.matrix.service.ExamSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam-sessions")
@RequiredArgsConstructor
public class ExamSessionController {

    private final ExamSessionService examSessionService;

    @PostMapping("/start")
    public ResponseEntity<ExamSessionResponse> startExam(
            @RequestBody StartExamRequest request,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamSessionResponse response = examSessionService.startExam(request, studentEmail);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/answer")
    public ResponseEntity<StudentAnswerResponse> submitAnswer(
            @RequestBody SubmitAnswerRequest request,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        StudentAnswerResponse response = examSessionService.submitAnswer(request, studentEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    public ResponseEntity<ExamSessionResponse> getActiveSession(Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamSessionResponse response = examSessionService.getActiveSession(studentEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<ExamSessionResponse> getSessionById(
            @PathVariable Integer sessionId,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamSessionResponse response = examSessionService.getSessionById(sessionId, studentEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{sessionId}/answers")
    public ResponseEntity<List<StudentAnswerResponse>> getSessionAnswers(
            @PathVariable Integer sessionId,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        List<StudentAnswerResponse> responses = examSessionService.getSessionAnswers(sessionId, studentEmail);
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/{sessionId}/submit")
    public ResponseEntity<ExamSessionResponse> submitExam(
            @PathVariable Integer sessionId,
            Authentication authentication) {
        String studentEmail = authentication.getName();
        ExamSessionResponse response = examSessionService.submitExam(sessionId, studentEmail);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-sessions")
    public ResponseEntity<List<ExamSessionResponse>> getMyExamSessions(Authentication authentication) {
        String studentEmail = authentication.getName();
        List<ExamSessionResponse> responses = examSessionService.getMyExamSessions(studentEmail);
        return ResponseEntity.ok(responses);
    }
}
