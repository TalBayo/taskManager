package com.example.taskManager.service.impl;


import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.TaskDTO;
import com.example.taskManager.enums.Category;
import com.example.taskManager.exceptions.BadRequestException;
import com.example.taskManager.exceptions.NotFoundException;
import com.example.taskManager.exceptions.UnauthorizedException;
import com.example.taskManager.model.Task;
import com.example.taskManager.model.User;
import com.example.taskManager.repository.TaskRepository;
import com.example.taskManager.repository.UserRepository;
import com.example.taskManager.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public ApiResponse<TaskDTO> createTask(TaskDTO newTask, String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new NotFoundException("User " + userEmail + " not found"));

        if (newTask.getTitle() == null || newTask.getTitle().isBlank()) {
            throw new BadRequestException("Title cannot be empty");
        }

        Task task = new Task();
        task.setTitle(newTask.getTitle());
        task.setDescription(newTask.getDescription());
        task.setCategory(Optional.ofNullable(newTask.getCategory()).orElse(Category.OTHER));
        task.setUser(user);

        log.info("Creating task for user: {}", userEmail);

        Task savedTask = taskRepository.save(task);

        return new ApiResponse<>(
                201,
                "Task created successfully",
                mapTaskToDTO(savedTask)
        );
    }

    @Override
    public ApiResponse<List<TaskDTO>> getTasksByUserAndCategory(String email, Category category) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User " + email + " not found"));

        List<Task> tasks = (category != null)
                ? taskRepository.findByUserAndCategory(user, category)
                : taskRepository.findByUser(user);

        List<TaskDTO> taskDTOS = tasks.stream()
                .map(this::mapTaskToDTO).toList();

        String message = (category != null) ?
                "Tasks retrieved for category: " + category : "All tasks retrieved";

        return new ApiResponse<>(200, message, taskDTOS);
    }

    @Override
    public ApiResponse<Void> deleteTask(Long id, String userEmail) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found"));

        if (!task.getUser().getEmail().equals(userEmail)) {
            throw new UnauthorizedException("You are not allowed to delete this task");
        }

        taskRepository.delete(task);

        return new ApiResponse<>(204, "Task deleted successfully", null);
    }


    @Override
    public ApiResponse<TaskDTO> toggleTaskCompletion(Long id, String email) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task not found"));

        if (!task.getUser().getEmail().equals(email)) {
            throw new UnauthorizedException("You are not allowed to edit this task");
        }

        task.setCompleted(!task.isCompleted());

        Task updatedTask = taskRepository.save(task);
        String status = task.isCompleted() ? "Completed" : "Pending";

        return new ApiResponse<>(200, "Task marked as: " + status, mapTaskToDTO(updatedTask));
    }

    private TaskDTO mapTaskToDTO(Task task) {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setCategory(task.getCategory());
        taskDTO.setCompleted(task.isCompleted());
        return taskDTO;
    }
}
