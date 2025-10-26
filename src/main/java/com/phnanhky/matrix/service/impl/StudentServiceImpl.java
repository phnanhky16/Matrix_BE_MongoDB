package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.student.StudentRequest;
import com.phnanhky.matrix.dto.student.StudentResponse;
import com.phnanhky.matrix.entity.Student;
import com.phnanhky.matrix.mapper.StudentMapper;
import com.phnanhky.matrix.repository.StudentRepository;
import com.phnanhky.matrix.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<StudentResponse> getStudentById(Integer id) {
        return studentRepository.findById(id)
                .map(studentMapper::toResponse);
    }

    @Override
    public Optional<StudentResponse> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email)
                .map(studentMapper::toResponse);
    }

    @Override
    public List<StudentResponse> getStudentsByStatus(String status) {
        Student.Status studentStatus = Student.Status.valueOf(status);
        return studentRepository.findByStatus(studentStatus).stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse getMyInfo(String email) {
        return studentRepository.findByEmail(email)
                .map(studentMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        Student student = studentMapper.toEntity(request);
        // Encode password
        if (request.getPassword() != null) {
            student.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        Student saved = studentRepository.save(student);
        return studentMapper.toResponse(saved);
    }

    @Override
    public StudentResponse updateStudent(Integer id, StudentRequest request) {
        return studentRepository.findById(id)
                .map(existing -> {
                    studentMapper.updateEntityFromRequest(request, existing);
                    // Encode password if provided
                    if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                        existing.setPassword(passwordEncoder.encode(request.getPassword()));
                    }
                    Student saved = studentRepository.save(existing);
                    return studentMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    @Override
    public StudentResponse updateMyInfo(String email, StudentRequest request) {
        return studentRepository.findByEmail(email)
                .map(existing -> {
                    studentMapper.updateEntityFromRequest(request, existing);
                    // Encode password if provided
                    if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                        existing.setPassword(passwordEncoder.encode(request.getPassword()));
                    }
                    Student saved = studentRepository.save(existing);
                    return studentMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));
    }

    @Override
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }
}
