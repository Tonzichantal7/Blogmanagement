package org.example.blogmanagement.Service.ServiceInterface;

import org.example.blogmanagement.mongo.Comment;

import java.util.List;

public interface CommentService {
    Comment createComment(Comment comment);
    List<Comment> getCommentsByPost(String postId);
    void deleteComment(String id);
}
