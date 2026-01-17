package org.example.final_project.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Setter
@Getter
public class PostCreateForm {
    @NotBlank(message = "Title cannot be blank")
    @Length(max = 50, message = "Title cannot exceed 50 characters")
    private String title;
    @NotBlank(message = "Content cannot be blank")
    @Length(max = 500, message = "Content cannot exceed 500 characters")
    private String content;
    @NotBlank(message = "Description cannot be blank")
    @Length(max = 200, message = "Description cannot exceed 200 characters")
    private String description;
}
