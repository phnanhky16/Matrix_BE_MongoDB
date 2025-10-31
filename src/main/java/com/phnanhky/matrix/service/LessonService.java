package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.lesson.LessonRequest;
import com.phnanhky.matrix.dto.lesson.LessonResponse;

import java.util.List;
import java.util.Optional;

public interface LessonService {
    List<LessonResponse> getAllLessons();
    Optional<LessonResponse> getLessonById(String id);
    List<LessonResponse> getLessonsByGradeId(String gradeId);
    List<LessonResponse> searchLessonsByTitle(String title);
    LessonResponse createLesson(LessonRequest request);
    LessonResponse updateLesson(String id, LessonRequest request);
    void deleteLesson(String id);
}
