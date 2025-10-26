package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
    List<Question> findByLessonLessonId(Integer lessonId);
    List<Question> findByLevelLevelId(Integer levelId);
    List<Question> findByQuestionTypeQuestionTypeId(Integer questionTypeId);
    List<Question> findByQuestionTextContaining(String text);
}
