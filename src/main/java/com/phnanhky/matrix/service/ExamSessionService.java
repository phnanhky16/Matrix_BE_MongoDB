package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.exam.ExamSessionResponse;
import com.phnanhky.matrix.dto.exam.StartExamRequest;
import com.phnanhky.matrix.dto.exam.StudentAnswerResponse;
import com.phnanhky.matrix.dto.exam.SubmitAnswerRequest;

import java.util.List;

public interface ExamSessionService {
    
    ExamSessionResponse startExam(StartExamRequest request, String studentEmail);
    
    StudentAnswerResponse submitAnswer(SubmitAnswerRequest request, String studentEmail);
    
    ExamSessionResponse getActiveSession(String studentEmail);
    
    ExamSessionResponse getSessionById(String sessionId, String studentEmail);
    
    List<StudentAnswerResponse> getSessionAnswers(String sessionId, String studentEmail);
    
    ExamSessionResponse submitExam(String sessionId, String studentEmail);
    
    List<ExamSessionResponse> getMyExamSessions(String studentEmail);
}
