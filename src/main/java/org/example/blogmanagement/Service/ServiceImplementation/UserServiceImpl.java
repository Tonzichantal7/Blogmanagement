package org.example.blogmanagement.Service.ServiceImplementation;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Exception.ResourceNotFoundException;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Repository.JpaRepo.PostRepository;
import org.example.blogmanagement.Repository.MongoRepo.CommentRepository;
import org.example.blogmanagement.Repository.MongoRepo.UserRepository;
import org.example.blogmanagement.Service.ServiceInterface.UserService;
import org.example.blogmanagement.mongo.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private  final PostRepository postRepository;
    private  final CommentRepository commentRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }


    @Override
    public User updateUser(Long id, User user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        // Delete all posts and their comments
        List<Post> posts = postRepository.findByUserId(id);
        for (Post post : posts) {
            // Delete comments of each post
            commentRepository.deleteAll(commentRepository.findByPostId(post.getId()));
        }
        // Delete all posts
        postRepository.deleteAll(posts);

        // Finally, delete the user
        userRepository.delete(user);
    }

    @Override
    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
}






