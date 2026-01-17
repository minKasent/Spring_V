package org.example.final_project.service;

import org.example.final_project.dto.PostDto;
import org.example.final_project.form.PostCreateForm;
import org.example.final_project.form.PostFilterForm;
import org.example.final_project.form.PostUpdateForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PostServiceImplV2 implements  PostService{

    @Override
    public Page<PostDto> findAll(PostFilterForm postFilterForm, Pageable pageable) {
        return null;
    }

    @Override
    public PostDto findById(Long id) {
        return null;
    }

    @Override
    public PostDto create(PostCreateForm postCreateForm) {
        return null;
    }

    @Override
    public PostDto update(Long id, PostUpdateForm postUpdateForm) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
