package org.example.blogmanagement.mongo;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import io.swagger.v3.oas.annotations.media.Schema;

@Document(collection = "comments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Comment document stored in MongoDB")
public class Comment {
    @Id
    @Schema(description = "Comment identifier", example = "671f0e0d9e7f5a0012a3c9b2")
    private String id;

    @NotBlank(message = "Post ID  is required!")
    @Schema(description = "Target post id", example = "671f0d7f9e7f5a0012a3c9ab")
    private String postId;

    @NotBlank(message = "Authur is required")
    @Schema(description = "Comment author name", example = "alice")
    private String author;

    @NotBlank(message = "Message cannot be empty!")
    @Schema(description = "Comment message body", example = "Great article!")
    private String message;
}
