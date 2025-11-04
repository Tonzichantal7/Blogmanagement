package org.example.blogmanagement.Repository.MongoRepo;

import org.example.blogmanagement.mongo.Comment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommentRepository extends MongoRepository <Comment, String> {
    List<Comment> findByPostId(String postId);
}
