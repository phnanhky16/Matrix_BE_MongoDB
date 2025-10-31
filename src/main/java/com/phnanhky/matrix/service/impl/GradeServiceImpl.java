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
    public Optional<GradeResponse> getGradeById(String id) {
        return gradeRepository.findById(id)
                .map(grade -> {
                    GradeResponse response = gradeMapper.toResponse(grade);
                    // Populate subject name if needed
                    if (grade.getSubjectId() != null) {
                        subjectRepository.findById(grade.getSubjectId())
                                .ifPresent(subject -> response.setSubjectName(subject.getSubjectName()));
                    }
                    return response;
                });
    }

    @Override
    public List<GradeResponse> getGradesBySubjectId(String subjectId) {
        return gradeRepository.findBySubjectId(subjectId).stream()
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
        // subjectId is already set by mapper
        Grade saved = gradeRepository.save(grade);
        GradeResponse response = gradeMapper.toResponse(saved);
        // Populate subject name
        if (saved.getSubjectId() != null) {
            subjectRepository.findById(saved.getSubjectId())
                    .ifPresent(subject -> response.setSubjectName(subject.getSubjectName()));
        }
        return response;
    }

    @Override
    public GradeResponse updateGrade(String id, GradeRequest request) {
        return gradeRepository.findById(id)
                .map(existing -> {
                    gradeMapper.updateEntityFromRequest(request, existing);
                    // subjectId is updated by mapper
                    Grade saved = gradeRepository.save(existing);
                    GradeResponse response = gradeMapper.toResponse(saved);
                    // Populate subject name
                    if (saved.getSubjectId() != null) {
                        subjectRepository.findById(saved.getSubjectId())
                                .ifPresent(subject -> response.setSubjectName(subject.getSubjectName()));
                    }
                    return response;
                })
                .orElseThrow(() -> new RuntimeException("Grade not found with id: " + id));
    }

    @Override
    public void deleteGrade(String id) {
        gradeRepository.deleteById(id);
    }
}
