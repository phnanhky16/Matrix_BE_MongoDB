package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Grade;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends MongoRepository<Grade, String> {
    List<Grade> findBySubjectId(String subjectId);
    List<Grade> findByGradeLevel(String gradeLevel);
}
