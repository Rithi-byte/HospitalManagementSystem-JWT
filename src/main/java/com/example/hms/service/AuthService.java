package com.example.hms.service;

import com.example.hms.config.JwtService;
import com.example.hms.dto.AuthRequest;
import com.example.hms.dto.AuthResponse;
import com.example.hms.entity.Role;
import com.example.hms.entity.User;
import com.example.hms.exception.BadRequestException;
import com.example.hms.exception.EmailAlreadyExistsException;
import com.example.hms.exception.InvalidCredentialsException;
import com.example.hms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

// Register, login and password checks
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // Saves a new user with an encoded password
    public AuthResponse registerUser(AuthRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new BadRequestException("Name is required");
        }
        String email = request.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email is already registered: " + email);
        }
        User user = User.builder()
                .name(request.getName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ADMIN)
                .build();
        userRepository.save(user);
        log.info("User registered: {}", email);
        return new AuthResponse(null, "User registered successfully", null);
    }

    // Checks the email and password, then returns a JWT token
    public AuthResponse loginUser(AuthRequest request) {
        User user = authenticate(request.getEmail(), request.getPassword());
        String token = jwtService.generateToken(user.getEmail());
        log.info("User logged in: {}", user.getEmail());
        return new AuthResponse(token, "Login successful", user.getEmail());
    }

    // Returns the user if the email and password are correct
    public User authenticate(String email, String password) {
        User user = userRepository.findByEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        return user;
    }
}
