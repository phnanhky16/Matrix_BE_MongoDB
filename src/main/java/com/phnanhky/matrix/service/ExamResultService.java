package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;

import java.util.List;

public interface ExamResultService {
    
    ExamResultResponse calculateAndSaveResult(Integer sessionId);
    
    List<ExamResultResponse> getMyResults(String studentEmail);
    
    ExamResultResponse getResultById(Integer resultId, String studentEmail);
    
    ExamResultResponse getResultBySessionId(Integer sessionId, String studentEmail);
}
