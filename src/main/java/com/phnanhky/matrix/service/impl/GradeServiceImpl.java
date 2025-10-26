package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.grade.GradeRequest;
import com.phnanhky.matrix.dto.grade.GradeResponse;
import com.phnanhky.matrix.entity.Grade;
import com.phnanhky.matrix.mapper.GradeMapper;
import com.phnanhky.matrix.repository.GradeRepository;
import com.phnanhky.matrix.repository.SubjectRepository;
import com.phnanhky.matrix.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final SubjectRepository subjectRepository;
    private final GradeMapper gradeMapper;

    @Override
    public List<GradeResponse> getAllGrades() {
        return gradeRepository.findAll().stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<GradeResponse> getGradeById(Integer id) {
        return gradeRepository.findById(id)
                .map(gradeMapper::toResponse);
    }

    @Override
    public List<GradeResponse> getGradesBySubjectId(Integer subjectId) {
        return gradeRepository.findBySubjectSubjectId(subjectId).stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<GradeResponse> getGradesByLevel(String level) {
        return gradeRepository.findByGradeLevel(level).stream()
                .map(gradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GradeResponse createGrade(GradeRequest request) {
        Grade grade = gradeMapper.toEntity(request);
        // Load subject
        if (request.getSubjectId() != null) {
            subjectRepository.findById(request.getSubjectId())
                    .ifPresent(grade::setSubject);
        }
        Grade saved = gradeRepository.save(grade);
        return gradeMapper.toResponse(saved);
    }

    @Override
    public GradeResponse updateGrade(Integer id, GradeRequest request) {
        return gradeRepository.findById(id)
                .map(existing -> {
                    gradeMapper.updateEntityFromRequest(request, existing);
                    // Load subject
                    if (request.getSubjectId() != null) {
                        subjectRepository.findById(request.getSubjectId())
                                .ifPresent(existing::setSubject);
                    }
                    Grade saved = gradeRepository.save(existing);
                    return gradeMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Grade not found with id: " + id));
    }

    @Override
    public void deleteGrade(Integer id) {
        gradeRepository.deleteById(id);
    }
}
