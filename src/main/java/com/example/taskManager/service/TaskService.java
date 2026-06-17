package com.example.taskManager.service;

import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.TaskDTO;
import com.example.taskManager.enums.Category;

import java.util.List;

public interface TaskService {

    ApiResponse<TaskDTO> createTask(TaskDTO newTask, String userEmail);

    ApiResponse<List<TaskDTO>> getTasksByUserAndCategory(String email, Category category);

    ApiResponse<Void> deleteTask(Long id, String email);

    ApiResponse<TaskDTO> toggleTaskCompletion(Long id, String email);
}
