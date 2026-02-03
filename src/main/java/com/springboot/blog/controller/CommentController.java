package com.springboot.blog.controller;

import com.springboot.blog.payload.CommentDto;
import com.springboot.blog.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CommentController {
    private CommentService commentService;
    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }
    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentDto> createComment(@Valid @RequestBody CommentDto commentDto
                    , @PathVariable(name = "postId") long postId){
        CommentDto newCommentDto =  commentService.createComment(postId,commentDto);
        return new ResponseEntity<>(newCommentDto, HttpStatus.CREATED);
    }
    @GetMapping("posts/{postId}/comments")
    public ResponseEntity<List<CommentDto>> getCommentsByPostId(@PathVariable(name = "postId") Long postId){
        List<CommentDto> commentDtos = commentService.getCommentsByPostId(postId);
        return ResponseEntity.ok().body(commentDtos);
    }
    @GetMapping("posts/{postId}/comments/{commentId}")
    public  ResponseEntity<CommentDto> getCommentById(@PathVariable(name = "postId") Long postId
                                ,@PathVariable(name = "commentId") Long commentId){
        CommentDto commentDto = commentService.getCommentById(postId,commentId);
        return ResponseEntity.ok().body(commentDto);
    }
    @PutMapping("posts/{postId}/comments/{commentId}")
    public ResponseEntity<CommentDto> updateCommentById(@Valid @RequestBody CommentDto commentDto,
                    @PathVariable(name = "postId") Long postId
                    ,@PathVariable(name = "commentId") Long commentId){
            CommentDto commentDto1 = commentService.updateCommentbyId(postId,commentId,commentDto);
            return new ResponseEntity<>(commentDto1, HttpStatus.OK);
    }
    @DeleteMapping("/posts/{postId}/comments/{id}")
    public ResponseEntity<String> deleteComment(@PathVariable(value = "postId")Long postId
            ,@PathVariable(value="id")Long commentId){
            commentService.deleteComment(postId,commentId);
            return new ResponseEntity<>("Comment deleted succesfully",HttpStatus.OK);
    }
}
