package org.example.blogmanagement.mongo;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;

@Document(collection = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Post document stored in MongoDB")
public class Post {
    @Id
    @Schema(description = "Post identifier", example = "671f0d7f9e7f5a0012a3c9ab")
    private String id;

    @NotBlank(message = "Title is required")
    @Schema(description = "Post title", example = "Getting started with Spring Boot")
    private String title;

    @NotBlank(message = "content is required")
    @Schema(description = "Post content body", example = "In this post, we explore...")
    private String content;
    @Schema(description = "Owner user id (from relational users)", example = "1")
    private Long userId;
    @Schema(description = "List of comment ids attached to this post")
    private List<String> comments;
}
