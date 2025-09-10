package com.lukascode.store.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "E-mail is required")
    @Email
    private String email;
    @NotBlank(message = "Password cannot be empty")
    private String password;
}
