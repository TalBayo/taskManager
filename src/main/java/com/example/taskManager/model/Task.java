package com.example.taskManager.model;

import com.example.taskManager.enums.Category;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tasks")
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Category category;

    private  boolean isCompleted = false;

    @JsonBackReference("users-tasks") // Prevents infinite loop when converting objects to JSON by skipping this field.
    @ManyToOne
    @JoinColumn(name = "user_id") // Specifies the foreign key column in the Task table that references the User entity
    private User user;
}
