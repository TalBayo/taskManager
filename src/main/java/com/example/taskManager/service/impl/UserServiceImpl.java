package com.example.taskManager.service.impl;


import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.UserDTO;
import com.example.taskManager.exceptions.BadRequestException;
import com.example.taskManager.exceptions.NotFoundException;
import com.example.taskManager.model.User;
import com.example.taskManager.repository.UserRepository;
import com.example.taskManager.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public ApiResponse<List<UserDTO>> getAllUsers() {
        List<UserDTO> userDTOS = userRepository.findAll().stream()
                .map(this::mapUserToUserDTO)
                .toList();

        return new ApiResponse<>(200, "Users retrieved successfully", userDTOS);
    }

    @Override
    public ApiResponse<UserDTO> getUserProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));

        return new ApiResponse<>(200, "Profile retrieved successfully"
                , mapUserToUserDTO(user));
    }

    @Override
    public ApiResponse<UserDTO> updateUserProfile(String email, UserDTO userDTO) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));

        if (userDTO.getEmail() != null && !userDTO.getEmail().isBlank()) {
            if (!userDTO.getEmail().equals(user.getEmail())
                    && userRepository.existsByEmail(userDTO.getEmail())) {
                throw new BadRequestException("Email already in use");
            }
            user.setEmail(userDTO.getEmail());
        }

        User updatedUser = userRepository.save(user);
        UserDTO updatedUserDto = mapUserToUserDTO(updatedUser);

        return new ApiResponse<>(200, "profile updated successfully", updatedUserDto);

    }


    private UserDTO mapUserToUserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setEmail(user.getEmail());
        userDTO.setRole(user.getRole());
        return userDTO;
    }
}
