package org.example.blogmanagement.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Service.ServiceInterface.UserService;
import org.example.blogmanagement.dto.UserRequestDto;
import org.example.blogmanagement.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User registration and management (PostgreSQL)")
public class UserController {
    private final UserService userService;

    @PostMapping("/addUser")
    @Operation(summary = "Create user", description = "Create a new user. Password is never returned in responses")
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto request) {
        User entity = new User();
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setPassword(request.getPassword());
        User saved = userService.createUser(entity);
        return ResponseEntity.ok(new UserResponseDto(saved.getId(), saved.getUsername(), saved.getEmail()));
    }

    @GetMapping
    @Operation(summary = "List users (paged)", description = "Returns a pageable list of users without passwords")
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<User> users = userService.getAllUsers(pageable);
        Page<UserResponseDto> dtoPage = users.map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getEmail()));
        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/all")
    @Operation(summary = "List users (all)", description = "Returns all users without passwords")
    public ResponseEntity<List<UserResponseDto>> getAllUsersList() {
        List<User> all = userService.getAllUsers();
        List<UserResponseDto> list = all.stream()
                .map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getEmail()))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by id", description = "Returns a single user without password")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(new UserResponseDto(user.getId(), user.getUsername(), user.getEmail()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Updates username/email/password; response omits password")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDto request) {
        User toUpdate = new User();
        toUpdate.setUsername(request.getUsername());
        toUpdate.setEmail(request.getEmail());
        toUpdate.setPassword(request.getPassword());
        User updated = userService.updateUser(id, toUpdate);
        return ResponseEntity.ok(new UserResponseDto(updated.getId(), updated.getUsername(), updated.getEmail()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Deletes a user and all their posts/comments")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    @Operation(summary = "Delete all users", description = "Deletes all users. Use with caution")
    public ResponseEntity<Void> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.noContent().build();
    }
}

