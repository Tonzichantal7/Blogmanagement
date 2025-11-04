package org.example.blogmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    @NotBlank(message = "UserName is required!!")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String username;

    @NotBlank(message = "Email is required!")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required!")
    private String password;
}


