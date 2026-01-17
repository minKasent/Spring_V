package org.example.final_project.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@AllArgsConstructor
public class CommentCreateForm {
    @NotBlank(message = "Name must not be blank")
    @Length(max = 50, message = "Name cannot exceed 50 characters")
    private String name;
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email must not be blank")
    @Length(max = 100, message = "Email cannot exceed 100 characters")
    private String email;
    @NotBlank(message = "Body must not be blank")
    @Length(max = 100, message = "Body cannot exceed 100 characters")
    private String body;
}
