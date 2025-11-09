package org.example.blogmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    @NotBlank(message = "UserName is required!!")
    @Size(max = 255, message = "Name must be less than 255 characters")
    @Schema(description = "Unique username", example = "alice")
    private String username;

    @NotBlank(message = "Email is required!")
    @Email(message = "Email must be valid")
    @Schema(description = "Valid email address", example = "alice@example.com")
    private String email;

    @NotBlank(message = "Password is required!")
    @Schema(description = "Raw password for registration", example = "secret123")
    private String password;
}


