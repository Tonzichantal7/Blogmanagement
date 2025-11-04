package org.example.blogmanagement.mongo;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "comments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    @Id
    private String id;

    @NotBlank(message = "Post ID  is required!")
    private String postId;

    @NotBlank(message = "Authur is required")
    private String author;

    @NotBlank(message = "Message cannot be empty!")
    private String message;
}
