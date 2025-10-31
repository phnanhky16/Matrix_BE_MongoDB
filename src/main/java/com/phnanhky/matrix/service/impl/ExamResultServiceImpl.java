package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;
import com.phnanhky.matrix.dto.exam.OptionDetail;
import com.phnanhky.matrix.dto.exam.QuestionResultDetail;
import com.phnanhky.matrix.entity.*;
import com.phnanhky.matrix.mapper.ExamResultMapper;
import com.phnanhky.matrix.repository.*;
import com.phnanhky.matrix.service.ExamResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamResultServiceImpl implements ExamResultService {

    private final ExamResultRepository examResultRepository;
    private final ExamSessionRepository examSessionRepository;
    private final StudentAnswerRepository studentAnswerRepository;
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final StudentRepository studentRepository;
    private final ExamResultMapper examResultMapper;
    private final OptionRepository optionRepository;

    @Override
    @Transactional
    public ExamResultResponse calculateAndSaveResult(String sessionId) {
        // TODO: Implement for MongoDB
        // Load session, answers, calculate score, save result
        throw new UnsupportedOperationException("Method needs to be reimplemented for MongoDB");
    }

    @Override
    public List<ExamResultResponse> getMyResults(String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<ExamResult> results = examResultRepository
                .findByStudentIdOrderByCreatedAtDesc(student.getStudentId());

        return results.stream()
                .map(this::buildDetailedResult)
                .collect(Collectors.toList());
    }

    @Override
    public ExamResultResponse getResultById(String resultId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamResult result = examResultRepository
                .findByResultIdAndStudentId(resultId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Result not found"));

        return buildDetailedResult(result);
    }

    @Override
    public ExamResultResponse getResultBySessionId(String sessionId, String studentEmail) {
        // TODO: Implement for MongoDB
        throw new UnsupportedOperationException("Method needs to be reimplemented for MongoDB");
    }

    private ExamResultResponse buildDetailedResult(ExamResult result) {
        // TODO: Implement for MongoDB - need to fetch related entities by IDs
        throw new UnsupportedOperationException("Method needs to be reimplemented for MongoDB");
    }
}
