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
    public Optional<LessonResponse> getLessonById(Integer id) {
        return lessonRepository.findById(id)
                .map(lessonMapper::toResponse);
    }

    @Override
    public List<LessonResponse> getLessonsByGradeId(Integer gradeId) {
        return lessonRepository.findByGradeGradeIdOrderByLessonOrder(gradeId).stream()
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
        // Load grade
        if (request.getGradeId() != null) {
            gradeRepository.findById(request.getGradeId())
                    .ifPresent(lesson::setGrade);
        }
        Lesson saved = lessonRepository.save(lesson);
        return lessonMapper.toResponse(saved);
    }

    @Override
    public LessonResponse updateLesson(Integer id, LessonRequest request) {
        return lessonRepository.findById(id)
                .map(existing -> {
                    lessonMapper.updateEntityFromRequest(request, existing);
                    // Load grade
                    if (request.getGradeId() != null) {
                        gradeRepository.findById(request.getGradeId())
                                .ifPresent(existing::setGrade);
                    }
                    Lesson saved = lessonRepository.save(existing);
                    return lessonMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
    }

    @Override
    public void deleteLesson(Integer id) {
        lessonRepository.deleteById(id);
    }
}
