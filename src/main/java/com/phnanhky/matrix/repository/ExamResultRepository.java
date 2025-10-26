package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamResultRepository extends JpaRepository<ExamResult, Integer> {
    
    List<ExamResult> findByStudentStudentIdOrderByCreatedAtDesc(Integer studentId);
    
    List<ExamResult> findByExamExamIdOrderByCreatedAtDesc(Integer examId);
    
    Optional<ExamResult> findByExamSessionSessionId(Integer sessionId);
    
    Optional<ExamResult> findByResultIdAndStudentStudentId(Integer resultId, Integer studentId);
    
    @Query("SELECT AVG(er.score) FROM ExamResult er WHERE er.exam.examId = :examId")
    Double getAverageScoreByExamId(@Param("examId") Integer examId);
    
    @Query("SELECT COUNT(er) FROM ExamResult er WHERE er.exam.examId = :examId AND er.passed = true")
    Long countPassedByExamId(@Param("examId") Integer examId);
    
    @Query("SELECT COUNT(er) FROM ExamResult er WHERE er.exam.examId = :examId")
    Long countTotalByExamId(@Param("examId") Integer examId);
}
