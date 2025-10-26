package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.StudentAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentAnswerRepository extends JpaRepository<StudentAnswer, Integer> {
    
    List<StudentAnswer> findByExamSessionSessionIdOrderByAnsweredAt(Integer sessionId);
    
    Optional<StudentAnswer> findByExamSessionSessionIdAndQuestionQuestionId(Integer sessionId, Integer questionId);
    
    Long countByExamSessionSessionId(Integer sessionId);
    
    Long countByExamSessionSessionIdAndIsCorrect(Integer sessionId, Boolean isCorrect);
    
    void deleteByExamSessionSessionId(Integer sessionId);
}
