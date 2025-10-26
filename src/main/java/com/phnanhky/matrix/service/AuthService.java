package com.phnanhky.matrix.service;

import com.phnanhky.matrix.dto.auth.LoginRequest;
import com.phnanhky.matrix.dto.auth.LoginResponse;
import com.phnanhky.matrix.dto.auth.RegisterRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    LoginResponse register(RegisterRequest request);
}
