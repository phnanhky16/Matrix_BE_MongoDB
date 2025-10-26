package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.questiontype.QuestionTypeRequest;
import com.phnanhky.matrix.dto.questiontype.QuestionTypeResponse;

import java.util.List;
import java.util.Optional;

public interface QuestionTypeService {
    List<QuestionTypeResponse> getAllQuestionTypes();
    Optional<QuestionTypeResponse> getQuestionTypeById(Integer id);
    Optional<QuestionTypeResponse> getQuestionTypeByName(String name);
    QuestionTypeResponse createQuestionType(QuestionTypeRequest request);
    QuestionTypeResponse updateQuestionType(Integer id, QuestionTypeRequest request);
    void deleteQuestionType(Integer id);
}
