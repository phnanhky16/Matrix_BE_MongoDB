package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.teacher.TeacherRequest;
import com.phnanhky.matrix.dto.teacher.TeacherResponse;
import com.phnanhky.matrix.entity.Teacher;
import com.phnanhky.matrix.mapper.TeacherMapper;
import com.phnanhky.matrix.repository.TeacherRepository;
import com.phnanhky.matrix.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<TeacherResponse> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(teacherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TeacherResponse> getTeacherById(Integer id) {
        return teacherRepository.findById(id)
                .map(teacherMapper::toResponse);
    }

    @Override
    public Optional<TeacherResponse> getTeacherByEmail(String email) {
        return teacherRepository.findByEmail(email)
                .map(teacherMapper::toResponse);
    }

    @Override
    public List<TeacherResponse> getTeachersByStatus(String status) {
        Teacher.TeacherStatus teacherStatus = Teacher.TeacherStatus.valueOf(status);
        return teacherRepository.findByStatus(teacherStatus).stream()
                .map(teacherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TeacherResponse getMyInfo(String email) {
        return teacherRepository.findByEmail(email)
                .map(teacherMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Teacher not found with email: " + email));
    }

    @Override
    public TeacherResponse createTeacher(TeacherRequest request) {
        Teacher teacher = teacherMapper.toEntity(request);
        // Encode password
        if (request.getPassword() != null) {
            teacher.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        Teacher saved = teacherRepository.save(teacher);
        return teacherMapper.toResponse(saved);
    }

    @Override
    public TeacherResponse updateTeacher(Integer id, TeacherRequest request) {
        return teacherRepository.findById(id)
                .map(existing -> {
                    teacherMapper.updateEntityFromRequest(request, existing);
                    // Encode password if provided
                    if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                        existing.setPassword(passwordEncoder.encode(request.getPassword()));
                    }
                    Teacher saved = teacherRepository.save(existing);
                    return teacherMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    @Override
    public TeacherResponse updateMyInfo(String email, TeacherRequest request) {
        return teacherRepository.findByEmail(email)
                .map(existing -> {
                    teacherMapper.updateEntityFromRequest(request, existing);
                    // Encode password if provided
                    if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                        existing.setPassword(passwordEncoder.encode(request.getPassword()));
                    }
                    Teacher saved = teacherRepository.save(existing);
                    return teacherMapper.toResponse(saved);
                })
                .orElseThrow(() -> new RuntimeException("Teacher not found with email: " + email));
    }

    @Override
    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);
    }
}
