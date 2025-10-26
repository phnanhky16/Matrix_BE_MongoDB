package com.phnanhky.matrix.controller;

import com.phnanhky.matrix.dto.auth.LoginRequest;
import com.phnanhky.matrix.dto.auth.LoginResponse;
import com.phnanhky.matrix.dto.auth.RegisterRequest;
import com.phnanhky.matrix.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        try {
            return ResponseEntity.ok(authService.login(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(LoginResponse.builder()
                            .message(e.getMessage())
                            .build());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterRequest request) {
        try {
            return ResponseEntity.ok(authService.register(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(LoginResponse.builder()
                            .message(e.getMessage())
                            .build());
        }
    }
}
