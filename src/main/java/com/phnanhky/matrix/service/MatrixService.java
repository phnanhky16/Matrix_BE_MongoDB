package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.matrix.CreateMatrixWithQuestionsRequest;
import com.phnanhky.matrix.dto.matrix.MatrixRequest;
import com.phnanhky.matrix.dto.matrix.MatrixResponse;
import com.phnanhky.matrix.dto.matrix.MatrixWithQuestionsResponse;

import java.util.List;
import java.util.Optional;

public interface MatrixService {
    List<MatrixResponse> getAllMatrices();
    Optional<MatrixResponse> getMatrixById(String id);
    List<MatrixResponse> getMatricesByExamId(String examId);
    List<MatrixResponse> searchMatricesByName(String name);
    MatrixResponse createMatrix(MatrixRequest request);
    MatrixResponse updateMatrix(String id, MatrixRequest request);
    void deleteMatrix(String id);

    // New method: Create matrix with automatic question selection and exam creation
    MatrixWithQuestionsResponse createMatrixWithQuestions(CreateMatrixWithQuestionsRequest request);
}
