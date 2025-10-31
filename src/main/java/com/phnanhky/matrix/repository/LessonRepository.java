package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Lesson;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends MongoRepository<Lesson, String> {
    List<Lesson> findByGradeIdOrderByLessonOrder(String gradeId);
    List<Lesson> findByLessonTitleContaining(String lessonTitle);
}
