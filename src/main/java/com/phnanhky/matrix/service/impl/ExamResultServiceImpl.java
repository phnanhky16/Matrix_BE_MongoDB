package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.exam.ExamResultResponse;
import com.phnanhky.matrix.dto.exam.OptionDetail;
import com.phnanhky.matrix.dto.exam.QuestionResultDetail;
import com.phnanhky.matrix.entity.*;
import com.phnanhky.matrix.mapper.ExamResultMapper;
import com.phnanhky.matrix.repository.*;
import com.phnanhky.matrix.service.ExamResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamResultServiceImpl implements ExamResultService {

    private final ExamResultRepository examResultRepository;
    private final ExamSessionRepository examSessionRepository;
    private final StudentAnswerRepository studentAnswerRepository;
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final StudentRepository studentRepository;
    private final ExamResultMapper examResultMapper;
    private final OptionRepository optionRepository;

    @Override
    @Transactional
    public ExamResultResponse calculateAndSaveResult(Integer sessionId) {
        // Load session
        ExamSession session = examSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        // Check if result already exists
        Optional<ExamResult> existingResult = examResultRepository.findByExamSessionSessionId(sessionId);
        if (existingResult.isPresent()) {
            return buildDetailedResult(existingResult.get());
        }

        // Get all answers for this session
        List<StudentAnswer> answers = studentAnswerRepository.findByExamSessionSessionIdOrderByAnsweredAt(sessionId);

        // Get all questions in the matrix with their marks
        List<MatrixQuestion> matrixQuestions = matrixQuestionRepository
                .findByMatrixMatrixId(session.getMatrix().getMatrixId());

        Map<Integer, Double> questionMarksMap = matrixQuestions.stream()
                .collect(Collectors.toMap(
                        mq -> mq.getQuestion().getQuestionId(),
                        MatrixQuestion::getMarksAllocated
                ));

        // Calculate statistics
        int totalQuestions = matrixQuestions.size();
        int correctAnswers = 0;
        int wrongAnswers = 0;
        double totalScore = 0.0;

        for (StudentAnswer answer : answers) {
            if (answer.getIsCorrect() != null && answer.getIsCorrect()) {
                correctAnswers++;
                Double marks = questionMarksMap.get(answer.getQuestion().getQuestionId());
                if (marks != null) {
                    totalScore += marks;
                }
            } else if (answer.getIsCorrect() != null && !answer.getIsCorrect()) {
                wrongAnswers++;
            }
        }

        int unansweredQuestions = totalQuestions - answers.size();
        double percentage = totalQuestions > 0 ? (correctAnswers * 100.0 / totalQuestions) : 0.0;
        
        // Determine if passed
        boolean passed = totalScore >= session.getExam().getPassingMarks();

        // Create result
        ExamResult result = ExamResult.builder()
                .examSession(session)
                .student(session.getStudent())
                .exam(session.getExam())
                .score(totalScore)
                .percentage(percentage)
                .totalQuestions(totalQuestions)
                .correctAnswers(correctAnswers)
                .wrongAnswers(wrongAnswers)
                .unansweredQuestions(unansweredQuestions)
                .passed(passed)
                .feedback(passed ? "Congratulations! You passed the exam." : "Unfortunately, you did not pass. Keep practicing!")
                .build();

        result = examResultRepository.save(result);

        return buildDetailedResult(result);
    }

    @Override
    public List<ExamResultResponse> getMyResults(String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<ExamResult> results = examResultRepository
                .findByStudentStudentIdOrderByCreatedAtDesc(student.getStudentId());

        return results.stream()
                .map(this::buildDetailedResult)
                .collect(Collectors.toList());
    }

    @Override
    public ExamResultResponse getResultById(Integer resultId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamResult result = examResultRepository
                .findByResultIdAndStudentStudentId(resultId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Result not found"));

        return buildDetailedResult(result);
    }

    @Override
    public ExamResultResponse getResultBySessionId(Integer sessionId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamSession session = examSessionRepository
                .findBySessionIdAndStudentStudentId(sessionId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        ExamResult result = examResultRepository.findByExamSessionSessionId(sessionId)
                .orElseThrow(() -> new RuntimeException("Result not found for this session"));

        return buildDetailedResult(result);
    }

    private ExamResultResponse buildDetailedResult(ExamResult result) {
        ExamResultResponse response = examResultMapper.toResponse(result);

        // Get all answers for detailed breakdown
        List<StudentAnswer> answers = studentAnswerRepository
                .findByExamSessionSessionIdOrderByAnsweredAt(result.getExamSession().getSessionId());

        // Get all questions in matrix
        List<MatrixQuestion> matrixQuestions = matrixQuestionRepository
                .findByMatrixMatrixId(result.getExamSession().getMatrix().getMatrixId());

        Map<Integer, StudentAnswer> answerMap = answers.stream()
                .collect(Collectors.toMap(
                        a -> a.getQuestion().getQuestionId(),
                        a -> a
                ));

        // Build question results
        List<QuestionResultDetail> questionResults = new ArrayList<>();
        
        for (MatrixQuestion mq : matrixQuestions) {
            Question question = mq.getQuestion();
            StudentAnswer answer = answerMap.get(question.getQuestionId());

            // Get all options for this question
            List<Options> options = optionRepository.findByQuestionQuestionIdOrderByOptionOrder(question.getQuestionId());
            
            List<OptionDetail> optionDetails = options.stream()
                    .map(opt -> OptionDetail.builder()
                            .optionId(opt.getOptionId())
                            .optionText(opt.getOptionText())
                            .isCorrect(opt.getIsCorrect())
                            .optionOrder(opt.getOptionOrder())
                            .build())
                    .collect(Collectors.toList());

            // Find correct option
            Options correctOption = options.stream()
                    .filter(Options::getIsCorrect)
                    .findFirst()
                    .orElse(null);

            QuestionResultDetail detail = QuestionResultDetail.builder()
                    .questionId(question.getQuestionId())
                    .questionText(question.getQuestionText())
                    .questionType(question.getQuestionType().getTypeName())
                    .marks(mq.getMarksAllocated().intValue())
                    .selectedOptionId(answer != null && answer.getSelectedOption() != null ? 
                            answer.getSelectedOption().getOptionId() : null)
                    .selectedOptionText(answer != null && answer.getSelectedOption() != null ? 
                            answer.getSelectedOption().getOptionText() : null)
                    .textAnswer(answer != null ? answer.getTextAnswer() : null)
                    .isCorrect(answer != null ? answer.getIsCorrect() : null)
                    .correctOptionId(correctOption != null ? correctOption.getOptionId() : null)
                    .correctOptionText(correctOption != null ? correctOption.getOptionText() : null)
                    .allOptions(optionDetails)
                    .build();

            questionResults.add(detail);
        }

        response.setQuestionResults(questionResults);

        return response;
    }
}
