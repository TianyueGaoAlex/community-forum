package com.tianyuegao.community_forum.controller;

import com.tianyuegao.community_forum.dto.CommentResponse;
import com.tianyuegao.community_forum.dto.CreateCommentRequest;
import com.tianyuegao.community_forum.dto.UpdateCommentRequest;
import com.tianyuegao.community_forum.entity.Comment;
import com.tianyuegao.community_forum.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CommentController {
    
    private final CommentService commentService;
    
    // 创建评论（需要登录）
    @PostMapping
    public ResponseEntity<?> createComment(@RequestBody CreateCommentRequest request,
                                          Authentication authentication) {
        try {
            String username = authentication.getName();
            
            Comment comment = commentService.createComment(
                request.getPostId(),
                request.getContent(),
                username
            );
            
            CommentResponse response = new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getPost().getId(),
                comment.getUser().getUsername()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 获取某个帖子的所有评论（公开）
    @GetMapping("/post/{postId}")
    public ResponseEntity<?> getCommentsByPostId(@PathVariable Long postId) {
        try {
            List<Comment> comments = commentService.getCommentsByPostId(postId);
            
            List<CommentResponse> responses = comments.stream()
                .map(comment -> new CommentResponse(
                    comment.getId(),
                    comment.getContent(),
                    comment.getPost().getId(),
                    comment.getUser().getUsername()
                ))
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 获取某个用户的所有评论（公开）
    @GetMapping("/user/{username}")
    public ResponseEntity<?> getCommentsByUsername(@PathVariable String username) {
        try {
            List<Comment> comments = commentService.getCommentsByUsername(username);
            
            List<CommentResponse> responses = comments.stream()
                .map(comment -> new CommentResponse(
                    comment.getId(),
                    comment.getContent(),
                    comment.getPost().getId(),
                    comment.getUser().getUsername()
                ))
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 更新评论（需要登录且是评论者本人）
    @PutMapping("/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Long id,
                                          @RequestBody UpdateCommentRequest request,
                                          Authentication authentication) {
        try {
            String username = authentication.getName();
            
            Comment comment = commentService.updateComment(
                id,
                request.getContent(),
                username
            );
            
            CommentResponse response = new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getPost().getId(),
                comment.getUser().getUsername()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 删除评论（需要登录且是评论者本人）
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id,
                                          Authentication authentication) {
        try {
            String username = authentication.getName();
            commentService.deleteComment(id, username);
            return ResponseEntity.ok("Comment deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}