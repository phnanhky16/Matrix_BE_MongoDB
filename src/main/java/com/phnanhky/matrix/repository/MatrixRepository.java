package com.phnanhky.matrix.repository;

import com.phnanhky.matrix.entity.Matrix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatrixRepository extends JpaRepository<Matrix, Integer> {
    List<Matrix> findByExamExamId(Integer examId);
    List<Matrix> findByMatrixNameContaining(String matrixName);
}
