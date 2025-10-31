package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;
import com.phnanhky.matrix.entity.Question;
import com.phnanhky.matrix.mapper.QuestionMapper;
import com.phnanhky.matrix.repository.QuestionRepository;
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
    private final QuestionMapper questionMapper;

    @Override
    public List<QuestionResponse> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<QuestionResponse> getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(questionMapper::toResponse);
    }

    @Override
    public List<QuestionResponse> getQuestionsByLessonId(String lessonId) {
        return questionRepository.findByLessonId(lessonId).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByLevelId(String levelId) {
        return questionRepository.findByLevelId(levelId).stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByQuestionTypeId(String questionTypeId) {
        return questionRepository.findByQuestionTypeId(questionTypeId).stream()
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
        // lessonId, questionTypeId, levelId are already set by mapper
        Question saved = questionRepository.save(question);
        return questionMapper.toResponse(saved);
    }

    @Override
    public QuestionResponse updateQuestion(String id, QuestionRequest request) {
        return questionRepository.findById(id)
                .map(existing -> {
                    questionMapper.updateEntityFromRequest(request, existing);
                    // IDs are updated by mapper
                    Question saved = questionRepository.save(existing);
                    return questionMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    @Override
    public void deleteQuestion(String id) {
        questionRepository.deleteById(id);
    }
}
