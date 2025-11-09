package org.example.blogmanagement.Service.ServiceImplementation;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.blogmanagement.Repository.MongoRepo.CommentRepository;
import org.example.blogmanagement.Repository.MongoRepo.PostRepository;
import org.example.blogmanagement.Service.ServiceInterface.PostService;
import org.example.blogmanagement.mongo.Comment;
import org.example.blogmanagement.mongo.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public Page<Post> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    @Override
    public Page<Post> searchPosts(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isEmpty()) {
            return postRepository.findAll(pageable);
        }
        return postRepository.searchByKeyword(keyword, pageable);
    }

    @Override
    public void deletePost(String id) {
        List<Comment> comments = commentRepository.findByPostId(id);
        if (comments != null && !comments.isEmpty()) {
            commentRepository.deleteAll(comments);
        }
        postRepository.deleteById(id);
    }


}
