package org.example.final_project.service;

import org.example.final_project.dto.PostDto;
import org.example.final_project.form.PostCreateForm;
import org.example.final_project.form.PostFilterForm;
import org.example.final_project.form.PostUpdateForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostService {
    Page<PostDto> findAll(PostFilterForm postFilterForm ,Pageable pageable);

    PostDto findById(Long id);

    PostDto create(PostCreateForm postCreateForm);

    PostDto update(Long id, PostUpdateForm postUpdateForm);

    void delete(Long id);
}
