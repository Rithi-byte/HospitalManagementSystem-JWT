package com.example.hms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
Create DTO Classes
- create AuthRequest
- create AuthResponse
- create PatientDto
*/
// Input for register (name, email, password) and login (email, password)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {

    // Needed only for register; checked in AuthService
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
