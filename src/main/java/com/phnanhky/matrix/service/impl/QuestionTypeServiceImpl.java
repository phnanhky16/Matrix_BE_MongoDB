package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.questiontype.QuestionTypeRequest;
import com.phnanhky.matrix.dto.questiontype.QuestionTypeResponse;
import com.phnanhky.matrix.entity.QuestionType;
import com.phnanhky.matrix.mapper.QuestionTypeMapper;
import com.phnanhky.matrix.repository.QuestionTypeRepository;
import com.phnanhky.matrix.service.QuestionTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionTypeServiceImpl implements QuestionTypeService {

    private final QuestionTypeRepository questionTypeRepository;
    private final QuestionTypeMapper questionTypeMapper;

    @Override
    public List<QuestionTypeResponse> getAllQuestionTypes() {
        return questionTypeRepository.findAll().stream()
                .map(questionTypeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<QuestionTypeResponse> getQuestionTypeById(Integer id) {
        return questionTypeRepository.findById(id)
                .map(questionTypeMapper::toResponse);
    }

    @Override
    public Optional<QuestionTypeResponse> getQuestionTypeByName(String typeName) {
        return questionTypeRepository.findByTypeName(typeName)
                .map(questionTypeMapper::toResponse);
    }

    @Override
    public QuestionTypeResponse createQuestionType(QuestionTypeRequest request) {
        QuestionType questionType = questionTypeMapper.toEntity(request);
        QuestionType saved = questionTypeRepository.save(questionType);
        return questionTypeMapper.toResponse(saved);
    }

    @Override
    public QuestionTypeResponse updateQuestionType(Integer id, QuestionTypeRequest request) {
        return questionTypeRepository.findById(id)
                .map(existing -> {
                    questionTypeMapper.updateEntityFromRequest(request, existing);
                    QuestionType saved = questionTypeRepository.save(existing);
                    return questionTypeMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("QuestionType not found with id: " + id));
    }

    @Override
    public void deleteQuestionType(Integer id) {
        questionTypeRepository.deleteById(id);
    }
}
