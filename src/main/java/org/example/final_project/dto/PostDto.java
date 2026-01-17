package org.example.final_project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostDto {
    // dto sẽ giúp không trả về các trường không cần thiết
    private String title;
    private String content;
    private String description;
    private String createdAt;
    private String updatedAt;

}
