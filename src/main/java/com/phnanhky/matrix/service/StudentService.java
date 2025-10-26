package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.student.StudentRequest;
import com.phnanhky.matrix.dto.student.StudentResponse;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<StudentResponse> getAllStudents();
    Optional<StudentResponse> getStudentById(Integer id);
    Optional<StudentResponse> getStudentByEmail(String email);
    List<StudentResponse> getStudentsByStatus(String status);
    StudentResponse getMyInfo(String email);
    StudentResponse createStudent(StudentRequest request);
    StudentResponse updateStudent(Integer id, StudentRequest request);
    StudentResponse updateMyInfo(String email, StudentRequest request);
    void deleteStudent(Integer id);
}
