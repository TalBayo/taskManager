package com.example.taskManager.service.impl;

import com.example.taskManager.dto.ApiResponse;
import com.example.taskManager.dto.Login;
import com.example.taskManager.dto.Register;
import com.example.taskManager.dto.UserDTO;
import com.example.taskManager.enums.Role;
import com.example.taskManager.exceptions.UserAlreadyExistsException;
import com.example.taskManager.model.User;
import com.example.taskManager.repository.UserRepository;
import com.example.taskManager.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;


    @Override
    public ApiResponse<?> register(Register regRequest) {

        // 1. Check if user exists
        if (userRepository.existsByEmail(regRequest.getEmail())) {
            throw new UserAlreadyExistsException(regRequest.getEmail());
        }

        // 2. Create user
        User user = new User();
        user.setEmail(regRequest.getEmail());
        user.setPassword(passwordEncoder.encode(regRequest.getPassword()));
        user.setRole(Role.USER);

        // 3. Save user to DB
        User savedUser = userRepository.save(user);

        // 4. Log registration
        log.info("New user registered: {}", savedUser.getEmail());

        // 5. Return response DTO
        return new ApiResponse<>(201, "User registered successfully", mapUserToDTO(savedUser));
    }


    /**
     * Login user with email and password.
     * Uses Spring Security AuthenticationManager.
     */
    @Override
    public ApiResponse<?> login(Login logRequest,
                                HttpServletRequest request) {
        try {
            // 1. Authenticate credentials
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            logRequest.getEmail(),
                            logRequest.getPassword()
                    )
            );

            // 2. Store authentication in security context (so Spring Security knows the user is authenticated)
            SecurityContextHolder.getContext().setAuthentication(authentication);

            HttpSession session = request.getSession(true);
            session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

            return new ApiResponse<>(200, "Login successful", null);

        } catch (BadCredentialsException e) {
            return new ApiResponse<>(401, "Invalid email or password", null);
        }
    }

    private UserDTO mapUserToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}
