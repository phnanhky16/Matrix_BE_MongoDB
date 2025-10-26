package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.ExamSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamSessionRepository extends JpaRepository<ExamSession, Integer> {
    
    List<ExamSession> findByStudentStudentIdOrderByStartTimeDesc(Integer studentId);
    
    List<ExamSession> findByStudentStudentIdAndStatusOrderByStartTimeDesc(Integer studentId, ExamSession.SessionStatus status);
    
    Optional<ExamSession> findByStudentStudentIdAndStatus(Integer studentId, ExamSession.SessionStatus status);
    
    List<ExamSession> findByExamExamIdOrderByStartTimeDesc(Integer examId);
    
    List<ExamSession> findByMatrixMatrixIdOrderByStartTimeDesc(Integer matrixId);
    
    Optional<ExamSession> findBySessionIdAndStudentStudentId(Integer sessionId, Integer studentId);
}
