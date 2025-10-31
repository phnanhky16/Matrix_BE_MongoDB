package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.ExamResult;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamResultRepository extends MongoRepository<ExamResult, String> {
    
    List<ExamResult> findByStudentIdOrderByCreatedAtDesc(String studentId);
    
    List<ExamResult> findByExamIdOrderByCreatedAtDesc(String examId);
    
    Optional<ExamResult> findBySessionId(String sessionId);
    
    Optional<ExamResult> findByResultIdAndStudentId(String resultId, String studentId);
    
    @Query("{ 'examId': ?0 }")
    List<ExamResult> findByExamIdCustom(String examId);
}
