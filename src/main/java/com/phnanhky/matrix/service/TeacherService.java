package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.teacher.TeacherRequest;
import com.phnanhky.matrix.dto.teacher.TeacherResponse;

import java.util.List;
import java.util.Optional;

public interface TeacherService {
    List<TeacherResponse> getAllTeachers();
    Optional<TeacherResponse> getTeacherById(Integer id);
    Optional<TeacherResponse> getTeacherByEmail(String email);
    List<TeacherResponse> getTeachersByStatus(String status);
    TeacherResponse getMyInfo(String email);
    TeacherResponse createTeacher(TeacherRequest request);
    TeacherResponse updateTeacher(Integer id, TeacherRequest request);
    TeacherResponse updateMyInfo(String email, TeacherRequest request);
    void deleteTeacher(Integer id);
}
