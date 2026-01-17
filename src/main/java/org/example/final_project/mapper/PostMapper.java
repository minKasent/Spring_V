package org.example.final_project.mapper;

import org.example.final_project.dto.PostDto;
import org.example.final_project.entity.Post;
import org.example.final_project.form.PostCreateForm;
import org.example.final_project.form.PostUpdateForm;

public class PostMapper {
    // mapper : chuyển đổi từ Form sang Entity
    public static Post map(PostCreateForm postCreateForm){
        var postEntity = new Post();
        postEntity.setTitle(postCreateForm.getTitle());
        postEntity.setContent(postCreateForm.getContent());
        postEntity.setDescription(postCreateForm.getDescription());
        return postEntity;
    }

    // mapper :  Chuyển đổi từ Entity sang Dto
    public static PostDto map(Post postEntity){
        var postDto = new PostDto(); // nếu ko set giá trị thì sẽ là default
        // set giá trị từ entity sang dto
        postDto.setTitle(postEntity.getTitle());
        postDto.setContent(postEntity.getContent());
        postDto.setDescription(postEntity.getDescription());
        postDto.setCreatedAt(postEntity.getCreatedAt().toString());
        postDto.setUpdatedAt(postEntity.getUpdatedAt().toString());
        return postDto;
    }

    // mapper : update dữ liệu từ form vào entity
    public static void map(PostUpdateForm postUpdateForm, Post postEntity){
        postEntity.setTitle(postUpdateForm.getTitle());// cập nhật giá trị từ form vào entity
        postEntity.setContent(postUpdateForm.getContent());
        postEntity.setDescription(postUpdateForm.getDescription());
    }
}
