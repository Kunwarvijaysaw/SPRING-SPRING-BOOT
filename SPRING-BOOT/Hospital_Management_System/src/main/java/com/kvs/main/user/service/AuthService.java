package com.kvs.main.user.service;

import com.kvs.main.user.dto.AuthResponse;
import com.kvs.main.user.dto.LoginRequest;
import com.kvs.main.user.dto.RegisterRequest;

public interface AuthService {

    // User Registration
    AuthResponse register(RegisterRequest request);

    // User Login
    AuthResponse login(LoginRequest request);

}