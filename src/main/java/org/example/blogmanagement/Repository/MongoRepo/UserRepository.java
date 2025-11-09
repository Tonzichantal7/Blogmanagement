package org.example.blogmanagement.Repository.MongoRepo;

import org.example.blogmanagement.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository  extends JpaRepository<User, Long> {
    Page<User> findAll(Pageable pageable);
    User findUserByUsername(String username);
    boolean existsByUsername(String username);
    User findUserByEmail(String email);

    User findByUsername(String username);

}
