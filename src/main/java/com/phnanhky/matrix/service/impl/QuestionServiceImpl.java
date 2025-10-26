package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;
import com.phnanhky.matrix.entity.Question;
import com.phnanhky.matrix.mapper.QuestionMapper;
import com.phnanhky.matrix.repository.LessonRepository;
import com.phnanhky.matrix.repository.LevelRepository;
import com.phnanhky.matrix.repository.QuestionRepository;
import com.phnanhky.matrix.repository.QuestionTypeRepository;
import com.phnanhky.matrix.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final LessonRepository lessonRepository;
    private final QuestionTypeRepository questionTypeRepository;
    private final LevelRepository levelRepository;
    private final QuestionMapper questionMapper;

    @Override
    public List<QuestionResponse> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<QuestionResponse> getQuestionById(Integer id) {
        return questionRepository.findById(id)
                .map(questionMapper::toResponse);
    }

    @Override
    public List<QuestionResponse> getQuestionsByLessonId(Integer lessonId) {
        return questionRepository.findByLessonLessonId(lessonId).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByLevelId(Integer levelId) {
        return questionRepository.findByLevelLevelId(levelId).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByQuestionTypeId(Integer questionTypeId) {
        return questionRepository.findByQuestionTypeQuestionTypeId(questionTypeId).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> searchQuestionsByText(String text) {
        return questionRepository.findByQuestionTextContaining(text).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionResponse createQuestion(QuestionRequest request) {
        Question question = questionMapper.toEntity(request);
        // Load relationships
        if (request.getLessonId() != null) {
            lessonRepository.findById(request.getLessonId())
                    .ifPresent(question::setLesson);
        }
        if (request.getQuestionTypeId() != null) {
            questionTypeRepository.findById(request.getQuestionTypeId())
                    .ifPresent(question::setQuestionType);
        }
        if (request.getLevelId() != null) {
            levelRepository.findById(request.getLevelId())
                    .ifPresent(question::setLevel);
        }
        Question saved = questionRepository.save(question);
        return questionMapper.toResponse(saved);
    }

    @Override
    public QuestionResponse updateQuestion(Integer id, QuestionRequest request) {
        return questionRepository.findById(id)
                .map(existing -> {
                    questionMapper.updateEntityFromRequest(request, existing);
                    // Load relationships
                    if (request.getLessonId() != null) {
                        lessonRepository.findById(request.getLessonId())
                                .ifPresent(existing::setLesson);
                    }
                    if (request.getQuestionTypeId() != null) {
                        questionTypeRepository.findById(request.getQuestionTypeId())
                                .ifPresent(existing::setQuestionType);
                    }
                    if (request.getLevelId() != null) {
                        levelRepository.findById(request.getLevelId())
                                .ifPresent(existing::setLevel);
                    }
                    Question saved = questionRepository.save(existing);
                    return questionMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    @Override
    public void deleteQuestion(Integer id) {
        questionRepository.deleteById(id);
    }
}
