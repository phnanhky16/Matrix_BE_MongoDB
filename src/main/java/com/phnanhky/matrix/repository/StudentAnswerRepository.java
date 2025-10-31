package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.StudentAnswer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentAnswerRepository extends MongoRepository<StudentAnswer, String> {
    
    List<StudentAnswer> findBySessionIdOrderByAnsweredAt(String sessionId);
    
    Optional<StudentAnswer> findBySessionIdAndQuestionId(String sessionId, String questionId);
    
    Long countBySessionId(String sessionId);
    
    Long countBySessionIdAndIsCorrect(String sessionId, Boolean isCorrect);
    
    void deleteBySessionId(String sessionId);
}
