package org.example.blogmanagement.Service.ServiceInterface;

import org.example.blogmanagement.mongo.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostService {
    Post createPost(Post post);
    Page<Post> getAllPosts(Pageable pageable);
    Page<Post> searchPosts(String keyword, Pageable pageable);


    void deletePost(String id);
}
