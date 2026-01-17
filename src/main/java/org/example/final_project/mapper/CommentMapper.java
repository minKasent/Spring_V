package org.example.final_project.mapper;

import org.example.final_project.dto.CommentDto;
import org.example.final_project.entity.Comment;
import org.example.final_project.form.CommentCreateForm;
import org.example.final_project.form.CommentUpdateForm;

public class CommentMapper {
    //mapper : map từ entity sang dto
    public static CommentDto map(Comment commentEntity){
        var commentDto = new CommentDto();
        commentDto.setId(commentEntity.getId());
        commentDto.setName(commentEntity.getName());
        commentDto.setEmail(commentEntity.getEmail());
        commentDto.setBody(commentEntity.getBody());
        commentDto.setCreatedAt(commentEntity.getCreatedAt());
        commentDto.setUpdatedAt(commentEntity.getUpdatedAt());
        return commentDto;
    }
    // mapper : map từ form sang entity
    public static Comment map(CommentCreateForm commentCreateForm){
        var comment = new Comment();
        comment.setName(commentCreateForm.getName());
        comment.setEmail(commentCreateForm.getEmail());
        comment.setBody(commentCreateForm.getBody());
        return comment;
    }
    // mapper : map từ ( update ) form sang entity
    public static void map(CommentUpdateForm commentUpdateForm,Comment commentEntity){
        commentEntity.setName(commentUpdateForm.getName());
        commentEntity.setEmail(commentUpdateForm.getEmail());
        commentEntity.setBody(commentUpdateForm.getBody());
    }
}
