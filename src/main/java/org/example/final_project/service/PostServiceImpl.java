package org.example.final_project.service;

import lombok.AllArgsConstructor;
import org.example.final_project.dto.PostDto;
import org.example.final_project.entity.Post;
import org.example.final_project.form.PostCreateForm;
import org.example.final_project.form.PostFilterForm;
import org.example.final_project.form.PostUpdateForm;
import org.example.final_project.mapper.PostMapper;
import org.example.final_project.repository.PostRepository;
import org.example.final_project.specification.PostSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Primary
public class PostServiceImpl implements PostService {
    private PostRepository postRepository;
    private ModelMapper modelMapper;

    @Override
    public Page<PostDto> findAll(PostFilterForm postFilterForm, Pageable pageable) {
        var spec = PostSpecification.buildSpec(postFilterForm);
        return postRepository.findAll(spec, pageable).map(post -> modelMapper.map(post, PostDto.class));
    }

    @Override
    public PostDto findById(Long id) {
        return postRepository.findById(id).map(PostMapper::map).orElse(null);// tìm kiếm theo id, nếu có thì map sang dto, nếu không có trả về null
    }

    @Override
    public PostDto create(PostCreateForm postCreateForm) {
        var post = PostMapper.map(postCreateForm); // thêm dữ liêu mới vào form, chuyển từ form sang entity, vì server chỉ làm việc với entity
        var savedPost = postRepository.save(post);// lưu entity vào db
        return PostMapper.map(savedPost);// chuyển entity sang dto và trả về

    }

    @Override
    public PostDto update(Long id, PostUpdateForm postUpdateForm) {
        var post = postRepository.findById(id).orElse(null);
        if (post == null) {// nếu không tìm thấy post với id truyền vào
            return null;// trả về null
        }
        PostMapper.map(postUpdateForm, post);// map dữ liệu từ form vào entity
        var savedPost = postRepository.save(post);// lưu entity đã được cập nhật vào db
        return PostMapper.map(savedPost);// chuyển entity sang dto và trả về
    }
    @Override
    public void delete(Long id) {
        postRepository.deleteById(id);// xóa post theo id
    }
}
