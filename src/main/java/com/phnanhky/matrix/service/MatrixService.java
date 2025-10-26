package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.matrix.CreateMatrixWithQuestionsRequest;
import com.phnanhky.matrix.dto.matrix.MatrixRequest;
import com.phnanhky.matrix.dto.matrix.MatrixResponse;
import com.phnanhky.matrix.dto.matrix.MatrixWithQuestionsResponse;

import java.util.List;
import java.util.Optional;

public interface MatrixService {
    List<MatrixResponse> getAllMatrices();
    Optional<MatrixResponse> getMatrixById(Integer id);
    List<MatrixResponse> getMatricesByExamId(Integer examId);
    List<MatrixResponse> searchMatricesByName(String name);
    MatrixResponse createMatrix(MatrixRequest request);
    MatrixResponse updateMatrix(Integer id, MatrixRequest request);
    void deleteMatrix(Integer id);

    // New method: Create matrix with automatic question selection and exam creation
    MatrixWithQuestionsResponse createMatrixWithQuestions(CreateMatrixWithQuestionsRequest request);
}
