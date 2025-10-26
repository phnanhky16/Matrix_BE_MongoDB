package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.lesson.LessonRequest;
import com.phnanhky.matrix.dto.lesson.LessonResponse;

import java.util.List;
import java.util.Optional;

public interface LessonService {
    List<LessonResponse> getAllLessons();
    Optional<LessonResponse> getLessonById(Integer id);
    List<LessonResponse> getLessonsByGradeId(Integer gradeId);
    List<LessonResponse> searchLessonsByTitle(String title);
    LessonResponse createLesson(LessonRequest request);
    LessonResponse updateLesson(Integer id, LessonRequest request);
    void deleteLesson(Integer id);
}
