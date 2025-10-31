package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Matrix;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatrixRepository extends MongoRepository<Matrix, String> {
    List<Matrix> findByExamId(String examId);
    List<Matrix> findByMatrixNameContaining(String matrixName);
}
