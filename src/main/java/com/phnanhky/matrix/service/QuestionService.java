package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;

import java.util.List;
import java.util.Optional;

public interface QuestionService {
    List<QuestionResponse> getAllQuestions();
    Optional<QuestionResponse> getQuestionById(Integer id);
    List<QuestionResponse> getQuestionsByLessonId(Integer lessonId);
    List<QuestionResponse> getQuestionsByLevelId(Integer levelId);
    List<QuestionResponse> getQuestionsByQuestionTypeId(Integer questionTypeId);
    QuestionResponse createQuestion(QuestionRequest request);
    QuestionResponse updateQuestion(Integer id, QuestionRequest request);
    void deleteQuestion(Integer id);
    List<QuestionResponse> searchQuestionsByText(String text);
}
