package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.MatrixQuestion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatrixQuestionRepository extends MongoRepository<MatrixQuestion, String> {
    
    List<MatrixQuestion> findByMatrixId(String matrixId);
    
    Long countByMatrixId(String matrixId);
    
    List<MatrixQuestion> findByQuestionId(String questionId);
    
    void deleteByMatrixId(String matrixId);
}
