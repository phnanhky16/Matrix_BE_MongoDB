package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    List<Lesson> findByGradeGradeIdOrderByLessonOrder(Integer gradeId);
    List<Lesson> findByLessonTitleContaining(String lessonTitle);
}
