package org.example.blogmanagement.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Service.ServiceInterface.UserService;
import org.example.blogmanagement.dto.UserRequestDto;
import org.example.blogmanagement.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/addUser")
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto request) {
        User entity = new User();
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setPassword(request.getPassword());
        User saved = userService.createUser(entity);
        return ResponseEntity.ok(new UserResponseDto(saved.getId(), saved.getUsername(), saved.getEmail()));
    }

    @GetMapping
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
    public ResponseEntity<List<UserResponseDto>> getAllUsersList() {
        List<User> all = userService.getAllUsers();
        List<UserResponseDto> list = all.stream()
                .map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getEmail()))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(new UserResponseDto(user.getId(), user.getUsername(), user.getEmail()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDto request) {
        User toUpdate = new User();
        toUpdate.setUsername(request.getUsername());
        toUpdate.setEmail(request.getEmail());
        toUpdate.setPassword(request.getPassword());
        User updated = userService.updateUser(id, toUpdate);
        return ResponseEntity.ok(new UserResponseDto(updated.getId(), updated.getUsername(), updated.getEmail()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.noContent().build();
    }
}

