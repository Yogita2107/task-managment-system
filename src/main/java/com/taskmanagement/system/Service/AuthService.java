package com.taskmanagement.system.Service;

import com.taskmanagement.system.DTO.Request.LoginRequest;
import com.taskmanagement.system.DTO.Request.RefreshTokenRequest;
import com.taskmanagement.system.DTO.Request.RegisterRequest;
import com.taskmanagement.system.DTO.Response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);
}
