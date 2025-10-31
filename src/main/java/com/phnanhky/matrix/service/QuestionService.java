package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.question.QuestionRequest;
import com.phnanhky.matrix.dto.question.QuestionResponse;

import java.util.List;
import java.util.Optional;

public interface QuestionService {
    List<QuestionResponse> getAllQuestions();
    Optional<QuestionResponse> getQuestionById(String id);
    List<QuestionResponse> getQuestionsByLessonId(String lessonId);
    List<QuestionResponse> getQuestionsByLevelId(String levelId);
    List<QuestionResponse> getQuestionsByQuestionTypeId(String questionTypeId);
    QuestionResponse createQuestion(QuestionRequest request);
    QuestionResponse updateQuestion(String id, QuestionRequest request);
    void deleteQuestion(String id);
    List<QuestionResponse> searchQuestionsByText(String text);
}
