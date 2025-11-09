package org.example.blogmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    @Schema(description = "User id", example = "1")
    private Long id;
    @Schema(description = "Username", example = "alice")
    private String username;
    @Schema(description = "Email address", example = "alice@example.com")
    private String email;
}


