package com.example.taskManager.controller;


import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.TaskDTO;
import com.example.taskManager.enums.Category;
import com.example.taskManager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<ApiResponse<TaskDTO>> createTask(
            @RequestBody TaskDTO taskDTO,
            Authentication authentication
    ) {
        String email = authentication.getName();

        ApiResponse<TaskDTO> response =
                taskService.createTask(taskDTO, email);


        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskDTO>>> getTasksByUserAndCategory(
            @RequestParam(required = false) Category category,
            Authentication authentication) {

        return ResponseEntity.ok(taskService.getTasksByUserAndCategory(authentication.getName(), category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteATask(
            @PathVariable Long id,
            Authentication authentication) {

        taskService.deleteTask(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskDTO>> toggleTaskCompletion(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(
                taskService.toggleTaskCompletion(id, authentication.getName())
        );
    }


}
