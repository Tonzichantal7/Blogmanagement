package org.example.blogmanagement.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "UserName is required!!")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String username;


    @NotBlank(message = "Email is required!")
    @Email(message = "Email must be valid")
    private String email;
    private String password;
}

