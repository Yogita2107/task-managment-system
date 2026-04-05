package com.taskmanagement.system.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.system.DTO.Request.LoginRequest;
import com.taskmanagement.system.DTO.Request.RefreshTokenRequest;
import com.taskmanagement.system.DTO.Request.RegisterRequest;
import com.taskmanagement.system.DTO.Response.ApiResponse;
import com.taskmanagement.system.DTO.Response.AuthResponse;
import com.taskmanagement.system.Service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	 private final AuthService authService;
	 @PostMapping("/register")
	 public ResponseEntity<ApiResponse<AuthResponse>> register(
	         @Valid @RequestBody RegisterRequest request) {

	     AuthResponse response = authService.register(request);

	     return ResponseEntity.ok(
	             new ApiResponse<>(true, "User registered successfully", response));
	 }

	 @PostMapping("/login")
	 public ResponseEntity<ApiResponse<AuthResponse>> login(
	         @Valid @RequestBody LoginRequest request) {

	     AuthResponse response = authService.login(request);

	     return ResponseEntity.ok(
	             new ApiResponse<>(true, "Login successful", response));
	 }

	    @PostMapping("/refresh")
	    public ResponseEntity<AuthResponse> refreshToken(
	            @Valid @RequestBody RefreshTokenRequest	 request) {

	        return ResponseEntity.ok(authService.refreshToken(request));
	    }
}
