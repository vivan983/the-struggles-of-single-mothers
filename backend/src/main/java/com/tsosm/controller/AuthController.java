package com.tsosm.controller;

import com.tsosm.dto.request.LoginRequest;
import com.tsosm.dto.request.RefreshTokenRequest;
import com.tsosm.dto.request.RegisterRequest;
import com.tsosm.dto.response.ApiResponse;
import com.tsosm.dto.response.JwtResponse;
import com.tsosm.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate with email and password to get JWT tokens")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@Valid @RequestBody LoginRequest request) {
        JwtResponse jwt = authService.login(request);
        return ResponseEntity.ok(ApiResponse.<JwtResponse>builder()
                .success(true).message("Login successful").data(jwt).build());
    }

    @PostMapping("/register")
    @Operation(summary = "User registration")
    public ResponseEntity<ApiResponse<JwtResponse>> register(@Valid @RequestBody RegisterRequest request) {
        JwtResponse jwt = authService.register(request);
        return ResponseEntity.status(201).body(ApiResponse.<JwtResponse>builder()
                .success(true).message("Registration successful").data(jwt).build());
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh JWT token")
    public ResponseEntity<ApiResponse<JwtResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        JwtResponse jwt = authService.refreshToken(request);
        return ResponseEntity.ok(ApiResponse.<JwtResponse>builder()
                .success(true).message("Token refreshed").data(jwt).build());
    }
}
