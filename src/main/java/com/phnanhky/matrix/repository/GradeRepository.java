package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Integer> {
    List<Grade> findBySubjectSubjectId(Integer subjectId);
    List<Grade> findByGradeLevel(String gradeLevel);
}
