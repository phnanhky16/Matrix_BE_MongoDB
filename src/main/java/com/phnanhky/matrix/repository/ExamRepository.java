package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Integer> {
    List<Exam> findByStatus(Exam.ExamStatus status);
    List<Exam> findByExamNameContaining(String examName);
}
