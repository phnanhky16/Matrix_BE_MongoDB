package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.subject.SubjectRequest;
import com.phnanhky.matrix.dto.subject.SubjectResponse;

import java.util.List;
import java.util.Optional;

public interface SubjectService {
    List<SubjectResponse> getAllSubjects();
    Optional<SubjectResponse> getSubjectById(String id);
    Optional<SubjectResponse> getSubjectByCode(String code);
    Optional<SubjectResponse> getSubjectByName(String name);
    SubjectResponse createSubject(SubjectRequest request);
    SubjectResponse updateSubject(String id, SubjectRequest request);
    void deleteSubject(String id);
}
