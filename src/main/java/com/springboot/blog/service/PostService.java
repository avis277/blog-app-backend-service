package com.springboot.blog.service;

import com.springboot.blog.model.Post;
import com.springboot.blog.payload.PostDto;
import com.springboot.blog.payload.PostResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PostService {
    PostResponse getAllPosts(int pageNo, int pageSize,String sortBy,String sortDir);
    PostDto createPost(PostDto postDto);
    PostDto updatePost(PostDto postDto,long id);
    void deletePost(long id);
    PostDto getPostById(long id);
    List<PostDto> getPostByCategoryId(Long categoryId);
}
