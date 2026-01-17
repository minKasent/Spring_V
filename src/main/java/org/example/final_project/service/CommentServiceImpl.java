package org.example.final_project.service;

import lombok.AllArgsConstructor;
import org.example.final_project.dto.CommentDto;
import org.example.final_project.entity.Comment;
import org.example.final_project.form.CommentCreateForm;
import org.example.final_project.form.CommentFilterForm;
import org.example.final_project.form.CommentUpdateForm;
import org.example.final_project.mapper.CommentMapper;
import org.example.final_project.repository.CommentRepository;
import org.example.final_project.repository.PostRepository;
import org.example.final_project.specification.CommentSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CommentServiceImpl implements CommentService {
    private CommentRepository commentRepository;
    private PostRepository postRepository;
    private ModelMapper modelMapper;

    @Override
    public Page<CommentDto> findAll(CommentFilterForm commentFilterForm, Pageable pageable) {
        var spec  = CommentSpecification.builSpec(commentFilterForm);
        return commentRepository.findAll(spec,pageable).map(comment -> modelMapper.map(comment, CommentDto.class));
    }

    @Override
    public CommentDto findById(Long id) {
        return commentRepository.findById(id).map(comment -> modelMapper.map(comment, CommentDto.class)).orElse(null);
    }

    @Override
    public Page<CommentDto> findByPostId(Long postId, Pageable pageable) {
        return commentRepository.findByPostId(postId, pageable).map(CommentMapper::map);
    }

    @Override
    public CommentDto create(CommentCreateForm commentCreateForm, Long postId) {
        var optional = postRepository.findById(postId);
        if (optional.isEmpty()) {
            return null;
        }
        var post = optional.get();
        var comment = modelMapper.map(commentCreateForm, Comment.class);
        comment.setPost(post);
        var savedComment = commentRepository.save(comment);
        return modelMapper.map(savedComment, CommentDto.class);
    }

    @Override
    public CommentDto update(Long id, CommentUpdateForm commentUpdateForm) {
        var optional = commentRepository.findById(id);
        if (optional.isEmpty()) {
            return null;
        }
        var comment = optional.get();
        modelMapper.map(commentUpdateForm, comment);
        var savedComment = commentRepository.save(comment);
        return modelMapper.map(savedComment, CommentDto.class);
    }

    @Override
    public void deleteById(Long id) {
        commentRepository.deleteById(id);
    }

    @Override
    public void deleteAllByPostId(Long postId) {
        commentRepository.deleteAllByPostId(postId);
    }
}