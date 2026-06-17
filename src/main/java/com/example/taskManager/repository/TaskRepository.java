package com.example.taskManager.repository;

import com.example.taskManager.enums.Category;
import com.example.taskManager.model.Task;
import com.example.taskManager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);

    List<Task> findByUserAndCategory(User user, Category category);


}
