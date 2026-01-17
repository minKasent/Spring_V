package org.example.final_project.service;

import org.example.final_project.dto.CommentDto;
import org.example.final_project.entity.Comment;
import org.example.final_project.form.CommentCreateForm;
import org.example.final_project.form.CommentFilterForm;
import org.example.final_project.form.CommentUpdateForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CommentService {
    Page<CommentDto> findAll(CommentFilterForm commentFilterForm, Pageable pageable);

    Page<CommentDto> findByPostId(Long postId, Pageable pageable);

    CommentDto findById(Long id);

    CommentDto create(CommentCreateForm commentCreateForm, Long postId);

    CommentDto update(Long id, CommentUpdateForm commentUpdateForm);

    void deleteById(Long id);

    void deleteAllByPostId(Long postId);
}
