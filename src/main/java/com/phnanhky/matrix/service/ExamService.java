package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.exam.ExamRequest;
import com.phnanhky.matrix.dto.exam.ExamResponse;

import java.util.List;
import java.util.Optional;

public interface ExamService {
    List<ExamResponse> getAllExams();
    Optional<ExamResponse> getExamById(Integer id);
    List<ExamResponse> getExamsByStatus(String status);
    List<ExamResponse> searchExamsByName(String name);
    ExamResponse createExam(ExamRequest request);
    ExamResponse updateExam(Integer id, ExamRequest request);
    void deleteExam(Integer id);
}
