package com.example.zingmp3.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequestDTO {
    @NotBlank(message = "Username cannot be empty")
    private String username;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email format is invalid")
    private String email;

    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;

    @Size(min = 3, message = "Display Name must contain at least 3 characters")
    private String displayName;
}
