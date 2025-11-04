package org.example.blogmanagement.Service.ServiceImplementation;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Repository.MongoRepo.CommentRepository;
import org.example.blogmanagement.Service.ServiceInterface.CommentService;
import org.example.blogmanagement.mongo.Comment;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;

    @Override
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentsByPost(String postId) {
        return commentRepository.findByPostId(postId);
    }

    @Override
    public void deleteComment(String id) {
        commentRepository.deleteById(id);
    }

}
