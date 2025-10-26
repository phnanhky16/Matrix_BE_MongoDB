package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.exam.ExamRequest;
import com.phnanhky.matrix.dto.exam.ExamResponse;
import com.phnanhky.matrix.entity.Exam;
import com.phnanhky.matrix.mapper.ExamMapper;
import com.phnanhky.matrix.repository.ExamRepository;
import com.phnanhky.matrix.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final ExamMapper examMapper;

    @Override
    public List<ExamResponse> getAllExams() {
        return examRepository.findAll().stream()
                .map(examMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ExamResponse> getExamById(Integer id) {
        return examRepository.findById(id)
                .map(examMapper::toResponse);
    }

    @Override
    public List<ExamResponse> getExamsByStatus(String status) {
        Exam.ExamStatus examStatus = Exam.ExamStatus.valueOf(status);
        return examRepository.findByStatus(examStatus).stream()
                .map(examMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExamResponse> searchExamsByName(String name) {
        return examRepository.findByExamNameContaining(name).stream()
                .map(examMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ExamResponse createExam(ExamRequest request) {
        Exam exam = examMapper.toEntity(request);
        Exam saved = examRepository.save(exam);
        return examMapper.toResponse(saved);
    }

    @Override
    public ExamResponse updateExam(Integer id, ExamRequest request) {
        return examRepository.findById(id)
                .map(existing -> {
                    examMapper.updateEntityFromRequest(request, existing);
                    Exam saved = examRepository.save(existing);
                    return examMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Exam not found with id: " + id));
    }

    @Override
    public void deleteExam(Integer id) {
        examRepository.deleteById(id);
    }
}
