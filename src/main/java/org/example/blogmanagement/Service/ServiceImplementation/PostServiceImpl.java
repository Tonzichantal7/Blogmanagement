package org.example.blogmanagement.Service;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.blogmanagement.Repository.CommentRepository;
import org.example.blogmanagement.Repository.PostRepository;
import org.example.blogmanagement.Service.ServiceInterfaces.PostService;
import org.example.blogmanagement.mongo.Comment;
import org.example.blogmanagement.mongo.Post;
import org.springframework.stereotype.Service;
import java.util.List;
@Data
@AllArgsConstructor
@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;


    @Override
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    @Override
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public List<Post> searchPosts(String keyword) {
        return postRepository.searchByKeyword(keyword);
    }

    @Override
    public void deletePost(String id) {
    List<Comment> comments = commentRepository.findByPostId(id);
    if(comments != null&& !comments.isEmpty()){
        commentRepository.deleteAll(comments);
    }
        postRepository.deleteById(id);
    }



}
