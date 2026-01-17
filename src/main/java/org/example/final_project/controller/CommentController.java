package org.example.final_project.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.final_project.dto.CommentDto;
import org.example.final_project.form.CommentCreateForm;
import org.example.final_project.form.CommentFilterForm;
import org.example.final_project.form.CommentUpdateForm;
import org.example.final_project.service.CommentService;
import org.example.final_project.validation.CommentIdExists;
import org.example.final_project.validation.PostIdExists;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@AllArgsConstructor
@Validated
public class CommentController {
    private CommentService commentService;
    @GetMapping("api/v1/comments")
    public Page<CommentDto> findAll(CommentFilterForm commentFilterForm, Pageable pageable){
        return commentService.findAll(commentFilterForm,pageable);
    }

    @GetMapping("api/v1/posts/{postId}/comments")
    public Page<CommentDto> findByPostId(@PathVariable("postId") @PostIdExists Long postId, Pageable pageable){
        return commentService.findByPostId(postId,pageable);
    }

    @GetMapping("api/v1/comments/{id}")
    public CommentDto findById(@PathVariable("id") @CommentIdExists Long id){
        return commentService.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("api/v1/post/{postId}/comments")
    public CommentDto createComment(@RequestBody @Valid CommentCreateForm commentCreateForm,
                                    @PathVariable("postId") @PostIdExists Long postId){
        return commentService.create(commentCreateForm, postId);
    }

    @PutMapping("api/v1/comments/{id}")
    public CommentDto updateComment(@RequestBody @Valid CommentUpdateForm commentUpdateForm,
                                    @PathVariable("id") @CommentIdExists Long id){
        return commentService.update(id, commentUpdateForm);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("api/v1/comments/{id}")
    public void deleteComment(@PathVariable("id") @CommentIdExists Long id){
        commentService.deleteById(id);
}

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("api/v1/posts/{postId}/comments")
    public void deleteCommentsByPostId(@PathVariable("postId") @PostIdExists Long postId) {
        commentService.deleteAllByPostId(postId);
    }
}