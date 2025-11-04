package org.example.blogmanagement.Repository.MongoRepo;

import org.example.blogmanagement.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository  extends JpaRepository<User, Long> {
    Page<User> findAll(Pageable pageable);
}
