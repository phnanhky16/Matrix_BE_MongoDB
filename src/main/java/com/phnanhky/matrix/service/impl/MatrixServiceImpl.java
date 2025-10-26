package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.matrix.CreateMatrixWithQuestionsRequest;
import com.phnanhky.matrix.dto.matrix.MatrixRequest;
import com.phnanhky.matrix.dto.matrix.MatrixResponse;
import com.phnanhky.matrix.dto.matrix.MatrixWithQuestionsResponse;
import com.phnanhky.matrix.entity.Exam;
import com.phnanhky.matrix.entity.Matrix;
import com.phnanhky.matrix.entity.MatrixQuestion;
import com.phnanhky.matrix.entity.Question;
import com.phnanhky.matrix.mapper.MatrixMapper;
import com.phnanhky.matrix.repository.ExamRepository;
import com.phnanhky.matrix.repository.MatrixQuestionRepository;
import com.phnanhky.matrix.repository.MatrixRepository;
import com.phnanhky.matrix.repository.QuestionRepository;
import com.phnanhky.matrix.service.MatrixService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatrixServiceImpl implements MatrixService {

    private final MatrixRepository matrixRepository;
    private final ExamRepository examRepository;
    private final QuestionRepository questionRepository;
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final MatrixMapper matrixMapper;

    @Override
    public List<MatrixResponse> getAllMatrices() {
        return matrixRepository.findAll().stream()
                .map(matrixMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<MatrixResponse> getMatrixById(Integer id) {
        return matrixRepository.findById(id)
                .map(matrixMapper::toResponse);
    }

    @Override
    public List<MatrixResponse> getMatricesByExamId(Integer examId) {
        return matrixRepository.findByExamExamId(examId).stream()
                .map(matrixMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<MatrixResponse> searchMatricesByName(String name) {
        return matrixRepository.findByMatrixNameContaining(name).stream()
                .map(matrixMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MatrixResponse createMatrix(MatrixRequest request) {
        Matrix matrix = matrixMapper.toEntity(request);
        // Load exam relationship
        if (request.getExamId() != null) {
            examRepository.findById(request.getExamId())
                    .ifPresent(matrix::setExam);
        }
        Matrix saved = matrixRepository.save(matrix);
        return matrixMapper.toResponse(saved);
    }

    @Override
    public MatrixResponse updateMatrix(Integer id, MatrixRequest request) {
        return matrixRepository.findById(id)
                .map(existing -> {
                    matrixMapper.updateEntityFromRequest(request, existing);
                    // Load exam relationship
                    if (request.getExamId() != null) {
                        examRepository.findById(request.getExamId())
                                .ifPresent(existing::setExam);
                    }
                    Matrix saved = matrixRepository.save(existing);
                    return matrixMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Matrix not found with id: " + id));
    }

    @Override
    public void deleteMatrix(Integer id) {
        matrixRepository.deleteById(id);
    }

    @Override
    @Transactional
    public MatrixWithQuestionsResponse createMatrixWithQuestions(CreateMatrixWithQuestionsRequest request) {
        // Step 1: Create the Exam first
        Exam exam = new Exam();
        exam.setExamName(request.getExamName());
        exam.setDescription(request.getExamDescription());
        exam.setDurationMinutes(request.getDurationMinutes());
        exam.setPassingMarks(request.getPassingMarks());
        exam.setExamDate(request.getExamDate());
        exam.setStatus(Exam.ExamStatus.DRAFT);
        exam.setCreatedAt(LocalDateTime.now());
        exam.setUpdatedAt(LocalDateTime.now());
        exam = examRepository.save(exam);

        // Step 2: Get questions based on selected lessons and levels
        List<Question> selectedQuestions = new ArrayList<>();

        if (request.getLessonIds() != null && !request.getLessonIds().isEmpty()) {
            for (Integer lessonId : request.getLessonIds()) {
                List<Question> lessonQuestions = questionRepository.findByLessonLessonId(lessonId);

                // Filter by levels if specified
                if (request.getLevelIds() != null && !request.getLevelIds().isEmpty()) {
                    lessonQuestions = lessonQuestions.stream()
                            .filter(q -> request.getLevelIds().contains(q.getLevel().getLevelId()))
                            .collect(Collectors.toList());
                }

                // Limit questions per lesson if specified
                if (request.getQuestionsPerLesson() != null && request.getQuestionsPerLesson() > 0) {
                    lessonQuestions = lessonQuestions.stream()
                            .limit(request.getQuestionsPerLesson())
                            .collect(Collectors.toList());
                }

                selectedQuestions.addAll(lessonQuestions);
            }
        }

        // Step 3: If specific level distribution is requested, adjust selection
        if (request.getEasyQuestions() != null || request.getMediumQuestions() != null || request.getHardQuestions() != null) {
            selectedQuestions = selectQuestionsByLevelDistribution(
                    selectedQuestions,
                    request.getEasyQuestions(),
                    request.getMediumQuestions(),
                    request.getHardQuestions()
            );
        }

        // Step 4: Calculate total marks
        double totalMarks = selectedQuestions.stream()
                .mapToDouble(q -> q.getMarks() != null ? q.getMarks() : 1.0)
                .sum();

        exam.setTotalMarks(totalMarks);
        exam = examRepository.save(exam);

        // Step 5: Create the Matrix
        Matrix matrix = new Matrix();
        matrix.setMatrixName(request.getMatrixName());
        matrix.setDescription(request.getMatrixDescription());
        matrix.setTotalQuestions(selectedQuestions.size());
        matrix.setExam(exam);
        matrix.setCreatedAt(LocalDateTime.now());
        matrix.setUpdatedAt(LocalDateTime.now());
        matrix = matrixRepository.save(matrix);

        // Step 6: Create MatrixQuestion relationships
        List<MatrixQuestion> matrixQuestions = new ArrayList<>();
        int order = 1;
        for (Question question : selectedQuestions) {
            MatrixQuestion mq = new MatrixQuestion();
            mq.setMatrix(matrix);
            mq.setQuestion(question);
            mq.setQuestionOrder(order++);
            mq.setMarksAllocated(question.getMarks() != null ? question.getMarks() : 1.0);
            mq.setCreatedAt(LocalDateTime.now());
            matrixQuestions.add(matrixQuestionRepository.save(mq));
        }

        // Step 7: Build and return response
        return buildMatrixWithQuestionsResponse(matrix, exam, matrixQuestions);
    }

    private List<Question> selectQuestionsByLevelDistribution(
            List<Question> allQuestions,
            Integer easyCount,
            Integer mediumCount,
            Integer hardCount) {

        List<Question> result = new ArrayList<>();

        // Assuming level IDs: 1=Easy/Nhận biết, 2=Medium/Thông hiểu, 3=Hard/Vận dụng
        if (easyCount != null && easyCount > 0) {
            List<Question> easyQuestions = allQuestions.stream()
                    .filter(q -> q.getLevel().getDifficultyScore() == 1)
                    .limit(easyCount)
                    .collect(Collectors.toList());
            result.addAll(easyQuestions);
        }

        if (mediumCount != null && mediumCount > 0) {
            List<Question> mediumQuestions = allQuestions.stream()
                    .filter(q -> q.getLevel().getDifficultyScore() == 2)
                    .limit(mediumCount)
                    .collect(Collectors.toList());
            result.addAll(mediumQuestions);
        }

        if (hardCount != null && hardCount > 0) {
            List<Question> hardQuestions = allQuestions.stream()
                    .filter(q -> q.getLevel().getDifficultyScore() == 3)
                    .limit(hardCount)
                    .collect(Collectors.toList());
            result.addAll(hardQuestions);
        }

        return result.isEmpty() ? allQuestions : result;
    }

    private MatrixWithQuestionsResponse buildMatrixWithQuestionsResponse(
            Matrix matrix,
            Exam exam,
            List<MatrixQuestion> matrixQuestions) {

        List<MatrixWithQuestionsResponse.QuestionSummary> questionSummaries = matrixQuestions.stream()
                .map(mq -> MatrixWithQuestionsResponse.QuestionSummary.builder()
                        .questionId(mq.getQuestion().getQuestionId())
                        .questionText(mq.getQuestion().getQuestionText())
                        .levelName(mq.getQuestion().getLevel().getLevelName())
                        .lessonTitle(mq.getQuestion().getLesson().getLessonTitle())
                        .marks(mq.getMarksAllocated())
                        .questionOrder(mq.getQuestionOrder())
                        .build())
                .collect(Collectors.toList());

        return MatrixWithQuestionsResponse.builder()
                .matrixId(matrix.getMatrixId())
                .matrixName(matrix.getMatrixName())
                .description(matrix.getDescription())
                .totalQuestions(matrix.getTotalQuestions())
                .examId(exam.getExamId())
                .examName(exam.getExamName())
                .durationMinutes(exam.getDurationMinutes())
                .totalMarks(exam.getTotalMarks())
                .passingMarks(exam.getPassingMarks())
                .questions(questionSummaries)
                .build();
    }
}
