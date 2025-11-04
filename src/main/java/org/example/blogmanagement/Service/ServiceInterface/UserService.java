package org.example.blogmanagement.Service.ServiceInterface;

import org.example.blogmanagement.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    User createUser(User user);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

    void deleteAllUsers();


    Page<User> getAllUsers(Pageable pageable);


    List<User> getAllUsers();

    User getUserById(Long id);

}
