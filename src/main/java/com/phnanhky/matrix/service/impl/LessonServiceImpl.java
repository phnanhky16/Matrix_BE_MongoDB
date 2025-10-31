package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.lesson.LessonRequest;
import com.phnanhky.matrix.dto.lesson.LessonResponse;
import com.phnanhky.matrix.entity.Lesson;
import com.phnanhky.matrix.mapper.LessonMapper;
import com.phnanhky.matrix.repository.GradeRepository;
import com.phnanhky.matrix.repository.LessonRepository;
import com.phnanhky.matrix.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final GradeRepository gradeRepository;
    private final LessonMapper lessonMapper;

    @Override
    public List<LessonResponse> getAllLessons() {
        return lessonRepository.findAll().stream()
                .map(lessonMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LessonResponse> getLessonById(String id) {
        return lessonRepository.findById(id)
                .map(lesson -> {
                    LessonResponse response = lessonMapper.toResponse(lesson);
                    // Populate grade name if needed
                    if (lesson.getGradeId() != null) {
                        gradeRepository.findById(lesson.getGradeId())
                                .ifPresent(grade -> response.setGradeName(grade.getGradeName()));
                    }
                    return response;
                });
    }

    @Override
    public List<LessonResponse> getLessonsByGradeId(String gradeId) {
        return lessonRepository.findByGradeIdOrderByLessonOrder(gradeId).stream()
                .map(lessonMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LessonResponse> searchLessonsByTitle(String title) {
        return lessonRepository.findByLessonTitleContaining(title).stream()
                .map(lessonMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public LessonResponse createLesson(LessonRequest request) {
        Lesson lesson = lessonMapper.toEntity(request);
        // gradeId is already set by mapper
        Lesson saved = lessonRepository.save(lesson);
        LessonResponse response = lessonMapper.toResponse(saved);
        // Populate grade name
        if (saved.getGradeId() != null) {
            gradeRepository.findById(saved.getGradeId())
                    .ifPresent(grade -> response.setGradeName(grade.getGradeName()));
        }
        return response;
    }

    @Override
    public LessonResponse updateLesson(String id, LessonRequest request) {
        return lessonRepository.findById(id)
                .map(existing -> {
                    lessonMapper.updateEntityFromRequest(request, existing);
                    // gradeId is updated by mapper
                    Lesson saved = lessonRepository.save(existing);
                    LessonResponse response = lessonMapper.toResponse(saved);
                    // Populate grade name
                    if (saved.getGradeId() != null) {
                        gradeRepository.findById(saved.getGradeId())
                                .ifPresent(grade -> response.setGradeName(grade.getGradeName()));
                    }
                    return response;
                })
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
    }

    @Override
    public void deleteLesson(String id) {
        lessonRepository.deleteById(id);
    }
}
