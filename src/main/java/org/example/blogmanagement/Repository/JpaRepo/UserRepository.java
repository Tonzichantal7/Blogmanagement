package org.example.blogmanagement.Repository.JpaRepo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.blogmanagement.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
	Page<User> findAll(Pageable pageable);
    User findUserByUsername(String username);
    boolean existsAllByUsername(String username);
    User findUserByEmail(String email);

    boolean existsByUsername(@NotBlank(message = "UserName is required!!") @Size(max = 255, message = "Name must be less than 255 characters") String username);
}
