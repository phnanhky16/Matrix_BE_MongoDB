package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.ExamSession;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamSessionRepository extends MongoRepository<ExamSession, String> {
    
    List<ExamSession> findByStudentIdOrderByStartTimeDesc(String studentId);
    
    List<ExamSession> findByStudentIdAndStatusOrderByStartTimeDesc(String studentId, ExamSession.SessionStatus status);
    
    Optional<ExamSession> findByStudentIdAndStatus(String studentId, ExamSession.SessionStatus status);
    
    List<ExamSession> findByExamIdOrderByStartTimeDesc(String examId);
    
    List<ExamSession> findByMatrixIdOrderByStartTimeDesc(String matrixId);
    
    Optional<ExamSession> findBySessionIdAndStudentId(String sessionId, String studentId);
}
