package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;

import java.util.List;

public interface ExamResultService {
    
    ExamResultResponse calculateAndSaveResult(String sessionId);
    
    List<ExamResultResponse> getMyResults(String studentEmail);
    
    ExamResultResponse getResultById(String resultId, String studentEmail);
    
    ExamResultResponse getResultBySessionId(String sessionId, String studentEmail);
}
