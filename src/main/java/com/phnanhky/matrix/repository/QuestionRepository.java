package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Question;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends MongoRepository<Question, String> {
    List<Question> findByLessonId(String lessonId);
    List<Question> findByLevelId(String levelId);
    List<Question> findByQuestionTypeId(String questionTypeId);
    List<Question> findByQuestionTextContaining(String text);
}
