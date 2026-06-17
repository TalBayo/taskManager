package com.example.taskManager.controller;


import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.UserDTO;
import com.example.taskManager.exceptions.UnauthorizedException;
import com.example.taskManager.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        log.info("Fetching all users");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserDTO>> getUserProfile(
            Authentication authentication
    ) {
        if (authentication == null) {
            throw new UnauthorizedException("User is not authenticated");
        }
        return ResponseEntity.ok(
                userService.getUserProfile(authentication.getName()));

    }

    @PatchMapping("/profile/update")
    public ResponseEntity<ApiResponse<UserDTO>> updateMyProfile(
            @RequestBody UserDTO userDTO,
            Authentication authentication
    ) {
        String email = authentication.getName();

        return ResponseEntity.ok(userService.updateUserProfile(email, userDTO));
    }

}
