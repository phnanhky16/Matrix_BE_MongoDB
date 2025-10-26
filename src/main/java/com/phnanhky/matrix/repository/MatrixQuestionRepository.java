package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.MatrixQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatrixQuestionRepository extends JpaRepository<MatrixQuestion, Integer> {
    
    List<MatrixQuestion> findByMatrixMatrixId(Integer matrixId);
    
    Long countByMatrixMatrixId(Integer matrixId);
    
    List<MatrixQuestion> findByQuestionQuestionId(Integer questionId);
    
    void deleteByMatrixMatrixId(Integer matrixId);
}
