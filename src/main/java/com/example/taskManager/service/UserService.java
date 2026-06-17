package com.example.taskManager.service;

import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.UserDTO;

import java.util.List;

public interface UserService {

    ApiResponse<List<UserDTO>> getAllUsers();

    ApiResponse<UserDTO> getUserProfile(String email);

    ApiResponse<UserDTO> updateUserProfile(String email, UserDTO userDTO);
}
