package com.springboot.blog.service;

import com.springboot.blog.exception.ResourceNotFoundException;
import com.springboot.blog.model.Category;
import com.springboot.blog.model.Post;
import com.springboot.blog.payload.PostDto;
import com.springboot.blog.payload.PostResponse;
import com.springboot.blog.repository.CategoryRepository;
import com.springboot.blog.repository.PostRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService{
    @Autowired
    private ModelMapper modelMapper;
   private final  PostRepository postRepository;
   private CategoryRepository categoryRepository;
   public PostServiceImpl(PostRepository postRepository,CategoryRepository categoryRepository){
       this.postRepository = postRepository;
       this.categoryRepository = categoryRepository;
   }
    @Override
    public PostResponse getAllPosts(int pageNo,int pageSize,String sortBy,String sortDir) {
       //if sort object is in ascending oreder than asc other wise descending
       Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
               : Sort.by(sortBy).descending();
       //create Pageable instance
        //Pageable pageable = PageRequest.of(pageNo,pageSize, Sort.by(sortBy));
        Pageable pageable = PageRequest.of(pageNo,pageSize, sort);
       Page<Post> listPage = postRepository.findAll(pageable);
       //get content for page object
        List<Post> listOfPosts = listPage.getContent();
       List<PostDto>  content = listOfPosts.stream().map(obj -> mapToDto(obj)).collect(Collectors.toList());
        PostResponse postResponse = new
                PostResponse(content,listPage.getNumber(),listPage.getSize(),listPage.getTotalElements()
                ,listPage.getTotalPages(),listPage.isLast());
       return postResponse;
    }

    @Override
    public PostDto createPost(PostDto postDto) {
       Category category = categoryRepository.findById(postDto.getCategoryId())
               .orElseThrow(() ->new ResourceNotFoundException("Category","id", postDto.getCategoryId()));
       Post post = mapToEntity(postDto);
       post.setCategory(category);
       Post newPost = postRepository.save(post);
       PostDto newPostDto = mapToDto(newPost);
       return newPostDto;
    }

    @Override
    public PostDto updatePost(PostDto postRequest, long id) {
       Post post = mapToEntity(postRequest);
       post = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","id",id));
       Category category = categoryRepository.findById(postRequest.getCategoryId())
                       .orElseThrow(() -> new ResourceNotFoundException("Category","id", postRequest.getCategoryId()));
       post.setTitle(postRequest.getTitle());
       post.setDescription(postRequest.getDescription());
       post.setContent(postRequest.getContent());
       post.setCategory(category);
       Post newPost = postRepository.save(post);
       PostDto postDto = mapToDto(newPost);
       return postDto;
    }

    @Override
    public void deletePost(long id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","id",id));
        postRepository.delete(post);
   }

    @Override
    public PostDto getPostById(long id) {
        Post result = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","id",id));
        PostDto postDto = mapToDto(result);
        return postDto;

       //Post post = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post","id",id));
        //return post;
    }

    @Override
    public List<PostDto> getPostByCategoryId(Long categoryId) {
       Category category = categoryRepository.findById(categoryId)
               .orElseThrow(() -> new ResourceNotFoundException("Category","id",categoryId));
       List<Post> posts = postRepository.findByCategoryId(categoryId);
       return posts.stream().map(post -> mapToDto(post)).collect(Collectors.toList());
    }


    //convert Entity to Dto
    public PostDto mapToDto(Post post){
       PostDto postDto = modelMapper.map(post,PostDto.class);
       return postDto;
    }
    public Post mapToEntity(PostDto postDto){
       Post post = modelMapper.map(postDto,Post.class);
       return  post;
    }

}
