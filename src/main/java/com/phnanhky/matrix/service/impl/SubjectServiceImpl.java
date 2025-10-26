package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.subject.SubjectRequest;
import com.phnanhky.matrix.dto.subject.SubjectResponse;
import com.phnanhky.matrix.entity.Subject;
import com.phnanhky.matrix.mapper.SubjectMapper;
import com.phnanhky.matrix.repository.SubjectRepository;
import com.phnanhky.matrix.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;

    @Override
    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(subjectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SubjectResponse> getSubjectById(Integer id) {
        return subjectRepository.findById(id)
                .map(subjectMapper::toResponse);
    }

    @Override
    public Optional<SubjectResponse> getSubjectByCode(String code) {
        return subjectRepository.findBySubjectCode(code)
                .map(subjectMapper::toResponse);
    }

    @Override
    public Optional<SubjectResponse> getSubjectByName(String name) {
        return subjectRepository.findBySubjectName(name)
                .map(subjectMapper::toResponse);
    }

    @Override
    public SubjectResponse createSubject(SubjectRequest request) {
        Subject subject = subjectMapper.toEntity(request);
        Subject saved = subjectRepository.save(subject);
        return subjectMapper.toResponse(saved);
    }

    @Override
    public SubjectResponse updateSubject(Integer id, SubjectRequest request) {
        return subjectRepository.findById(id)
                .map(existing -> {
                    subjectMapper.updateEntityFromRequest(request, existing);
                    Subject saved = subjectRepository.save(existing);
                    return subjectMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + id));
    }

    @Override
    public void deleteSubject(Integer id) {
        subjectRepository.deleteById(id);
    }
}
