package com.example.taskManager.service;

import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.Login;
import com.example.taskManager.dto.Register;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    ApiResponse<?> register(Register regRequest);
    ApiResponse<?> login(Login logRequest, HttpServletRequest request);


}
