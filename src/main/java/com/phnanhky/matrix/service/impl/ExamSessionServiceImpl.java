package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.exam.ExamSessionResponse;
import com.phnanhky.matrix.dto.exam.StartExamRequest;
import com.phnanhky.matrix.dto.exam.StudentAnswerResponse;
import com.phnanhky.matrix.dto.exam.SubmitAnswerRequest;
import com.phnanhky.matrix.entity.*;
import com.phnanhky.matrix.mapper.ExamSessionMapper;
import com.phnanhky.matrix.mapper.StudentAnswerMapper;
import com.phnanhky.matrix.repository.*;
import com.phnanhky.matrix.service.ExamResultService;
import com.phnanhky.matrix.service.ExamSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamSessionServiceImpl implements ExamSessionService {

    private final ExamSessionRepository examSessionRepository;
    private final StudentAnswerRepository studentAnswerRepository;
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final MatrixRepository matrixRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final ExamSessionMapper examSessionMapper;
    private final StudentAnswerMapper studentAnswerMapper;
    private final ExamResultService examResultService;

    @Override
    @Transactional
    public ExamSessionResponse startExam(StartExamRequest request, String studentEmail) {
        // Check if student has active session
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Optional<ExamSession> activeSession = examSessionRepository
                .findByStudentStudentIdAndStatus(student.getStudentId(), ExamSession.SessionStatus.IN_PROGRESS);
        
        if (activeSession.isPresent()) {
            throw new RuntimeException("You already have an active exam session");
        }

        // Validate exam and matrix
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        
        Matrix matrix = matrixRepository.findById(request.getMatrixId())
                .orElseThrow(() -> new RuntimeException("Matrix not found"));

        // Create new session
        ExamSession session = ExamSession.builder()
                .student(student)
                .exam(exam)
                .matrix(matrix)
                .startTime(LocalDateTime.now())
                .status(ExamSession.SessionStatus.IN_PROGRESS)
                .timeSpent(0)
                .build();

        session = examSessionRepository.save(session);

        // Map to response
        ExamSessionResponse response = examSessionMapper.toResponse(session);
        
        // Get total questions from matrix
        Long totalQuestions = matrixQuestionRepository.countByMatrixMatrixId(matrix.getMatrixId());
        response.setTotalQuestions(totalQuestions.intValue());

        return response;
    }

    @Override
    @Transactional
    public StudentAnswerResponse submitAnswer(SubmitAnswerRequest request, String studentEmail) {
        // Verify session belongs to student
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamSession session = examSessionRepository
                .findBySessionIdAndStudentStudentId(request.getSessionId(), student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Session not found or does not belong to you"));

        if (session.getStatus() != ExamSession.SessionStatus.IN_PROGRESS) {
            throw new RuntimeException("Exam session is not in progress");
        }

        // Validate question
        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        // Check if answer already exists
        Optional<StudentAnswer> existingAnswer = studentAnswerRepository
                .findByExamSessionSessionIdAndQuestionQuestionId(session.getSessionId(), question.getQuestionId());

        StudentAnswer answer;
        if (existingAnswer.isPresent()) {
            // Update existing answer
            answer = existingAnswer.get();
        } else {
            // Create new answer
            answer = new StudentAnswer();
            answer.setExamSession(session);
            answer.setQuestion(question);
        }

        // Set answer data
        if (request.getSelectedOptionId() != null) {
            Options option = optionRepository.findById(request.getSelectedOptionId())
                    .orElseThrow(() -> new RuntimeException("Option not found"));
            answer.setSelectedOption(option);
            answer.setIsCorrect(option.getIsCorrect());
        }

        if (request.getTextAnswer() != null) {
            answer.setTextAnswer(request.getTextAnswer());
            // For text answers, correctness will be evaluated later (or set to null)
            answer.setIsCorrect(null);
        }

        answer.setAnsweredAt(LocalDateTime.now());
        answer = studentAnswerRepository.save(answer);

        return studentAnswerMapper.toResponse(answer);
    }

    @Override
    public ExamSessionResponse getActiveSession(String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamSession session = examSessionRepository
                .findByStudentStudentIdAndStatus(student.getStudentId(), ExamSession.SessionStatus.IN_PROGRESS)
                .orElseThrow(() -> new RuntimeException("No active exam session found"));

        ExamSessionResponse response = examSessionMapper.toResponse(session);
        
        // Get total questions and answered count
        Long totalQuestions = matrixQuestionRepository.countByMatrixMatrixId(session.getMatrix().getMatrixId());
        Long answeredCount = studentAnswerRepository.countByExamSessionSessionId(session.getSessionId());
        
        response.setTotalQuestions(totalQuestions.intValue());

        return response;
    }

    @Override
    public ExamSessionResponse getSessionById(Integer sessionId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamSession session = examSessionRepository
                .findBySessionIdAndStudentStudentId(sessionId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        ExamSessionResponse response = examSessionMapper.toResponse(session);
        
        Long totalQuestions = matrixQuestionRepository.countByMatrixMatrixId(session.getMatrix().getMatrixId());
        response.setTotalQuestions(totalQuestions.intValue());

        return response;
    }

    @Override
    public List<StudentAnswerResponse> getSessionAnswers(Integer sessionId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Verify session belongs to student
        examSessionRepository.findBySessionIdAndStudentStudentId(sessionId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        List<StudentAnswer> answers = studentAnswerRepository.findByExamSessionSessionIdOrderByAnsweredAt(sessionId);
        
        return answers.stream()
                .map(studentAnswerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExamSessionResponse submitExam(Integer sessionId, String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        ExamSession session = examSessionRepository
                .findBySessionIdAndStudentStudentId(sessionId, student.getStudentId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (session.getStatus() != ExamSession.SessionStatus.IN_PROGRESS) {
            throw new RuntimeException("Exam session is not in progress");
        }

        // Calculate time spent
        long timeSpent = ChronoUnit.SECONDS.between(session.getStartTime(), LocalDateTime.now());
        
        // Update session
        session.setEndTime(LocalDateTime.now());
        session.setStatus(ExamSession.SessionStatus.SUBMITTED);
        session.setTimeSpent((int) timeSpent);
        session = examSessionRepository.save(session);

        // Calculate result
        examResultService.calculateAndSaveResult(sessionId);

        ExamSessionResponse response = examSessionMapper.toResponse(session);
        Long totalQuestions = matrixQuestionRepository.countByMatrixMatrixId(session.getMatrix().getMatrixId());
        response.setTotalQuestions(totalQuestions.intValue());

        return response;
    }

    @Override
    public List<ExamSessionResponse> getMyExamSessions(String studentEmail) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<ExamSession> sessions = examSessionRepository
                .findByStudentStudentIdOrderByStartTimeDesc(student.getStudentId());

        return sessions.stream()
                .map(session -> {
                    ExamSessionResponse response = examSessionMapper.toResponse(session);
                    Long totalQuestions = matrixQuestionRepository.countByMatrixMatrixId(session.getMatrix().getMatrixId());
                    response.setTotalQuestions(totalQuestions.intValue());
                    return response;
                })
                .collect(Collectors.toList());
    }
}
