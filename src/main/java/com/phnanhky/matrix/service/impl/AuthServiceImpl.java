package com.phnanhky.matrix.service.impl;

import com.phnanhky.matrix.dto.auth.LoginRequest;
import com.phnanhky.matrix.dto.auth.LoginResponse;
import com.phnanhky.matrix.dto.auth.RegisterRequest;
import com.phnanhky.matrix.entity.Teacher;
import com.phnanhky.matrix.repository.TeacherRepository;
import com.phnanhky.matrix.security.JwtTokenUtil;
import com.phnanhky.matrix.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;

    @Override
    public LoginResponse login(LoginRequest request) {
        Teacher teacher = teacherRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Teacher not found with email: " + request.getEmail()));

        if (!passwordEncoder.matches(request.getPassword(), teacher.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (teacher.getStatus() != Teacher.TeacherStatus.ACTIVE) {
            throw new RuntimeException("Teacher account is not active");
        }

        String token = jwtTokenUtil.generateToken(teacher.getEmail(), "TEACHER", teacher.getTeacherId());

        return LoginResponse.builder()
                .token(token)
                .role("TEACHER")
                .userId(teacher.getTeacherId())
                .email(teacher.getEmail())
                .firstName(teacher.getFirstName())
                .lastName(teacher.getLastName())
                .message("Login successful")
                .build();
    }

    @Override
    public LoginResponse register(RegisterRequest request) {
        if (teacherRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Teacher teacher = Teacher.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .status(Teacher.TeacherStatus.ACTIVE)
                .build();

        teacher = teacherRepository.save(teacher);

        String token = jwtTokenUtil.generateToken(teacher.getEmail(), "TEACHER", teacher.getTeacherId());

        return LoginResponse.builder()
                .token(token)
                .role("TEACHER")
                .userId(teacher.getTeacherId())
                .email(teacher.getEmail())
                .firstName(teacher.getFirstName())
                .lastName(teacher.getLastName())
                .message("Registration successful")
                .build();
    }
}
