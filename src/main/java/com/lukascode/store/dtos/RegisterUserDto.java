package com.lukascode.store.dtos;

import com.lukascode.store.validation.Lowercase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterUserDto {

    @NotBlank
    @Size( max = 255, message = "Name must be less than 255 char")
    private String name;

    @NotBlank
    @Email
    @Lowercase(message = "email mus be in lowercase")
    private String email;

    @NotBlank
    @Size(min = 6, max = 25, message = "Password must be between 6 and 25 char")
    private String password;
}
