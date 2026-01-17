package org.example.final_project.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.final_project.dto.PostDto;
import org.example.final_project.entity.Post;
import org.example.final_project.form.PostCreateForm;
import org.example.final_project.form.PostFilterForm;
import org.example.final_project.form.PostUpdateForm;
import org.example.final_project.service.PostService;
import org.example.final_project.validation.PostIdExists;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/posts")
@Validated
@CrossOrigin("*")
public class PostController {
    private final PostService postService;

    @GetMapping("")
    public Page<PostDto> findAllPost(PostFilterForm postFilterForm, Pageable pageable){
        return postService.findAll(postFilterForm,pageable);
    }
    @GetMapping("/{id}")
    public PostDto findById(@PathVariable("id") @PostIdExists Long id){
        return postService.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")
    public PostDto createPost(@RequestBody @Valid PostCreateForm postCreateForm ){
        return postService.create(postCreateForm);
    }
    @PutMapping("/{id}")
    public PostDto updatePost(@RequestBody @Valid PostUpdateForm postUpdateForm, @PathVariable("id") @PostIdExists Long id){
        return postService.update(id,postUpdateForm);
    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable("id") @PostIdExists Long id){
        postService.delete(id);
    }
}