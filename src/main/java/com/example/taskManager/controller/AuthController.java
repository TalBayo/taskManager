package com.example.taskManager.controller;

import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.Login;
import com.example.taskManager.dto.Register;
import com.example.taskManager.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<?>> register(
            @Valid @RequestBody Register regRequest
    ) {
        return ResponseEntity.status(201)
                .body(authService.register(regRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<?>> login(
            @Valid @RequestBody Login logRequest,
            HttpServletRequest request
    ) {
        return ResponseEntity.status(200)
                .body(authService.login(logRequest, request));
    }
}
