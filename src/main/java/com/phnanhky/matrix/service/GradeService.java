package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.grade.GradeRequest;
import com.phnanhky.matrix.dto.grade.GradeResponse;

import java.util.List;
import java.util.Optional;

public interface GradeService {
    List<GradeResponse> getAllGrades();
    Optional<GradeResponse> getGradeById(String id);
    List<GradeResponse> getGradesBySubjectId(String subjectId);
    List<GradeResponse> getGradesByLevel(String level);
    GradeResponse createGrade(GradeRequest request);
    GradeResponse updateGrade(String id, GradeRequest request);
    void deleteGrade(String id);
}
