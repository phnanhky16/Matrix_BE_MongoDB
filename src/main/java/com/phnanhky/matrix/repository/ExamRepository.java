package com.phnanhky.matrix.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.phnanhky.matrix.entity.Exam;

@Repository
public interface ExamRepository extends MongoRepository<Exam, String> {
    List<Exam> findByStatus(Exam.ExamStatus status);
    List<Exam> findByExamNameContaining(String examName);
}
