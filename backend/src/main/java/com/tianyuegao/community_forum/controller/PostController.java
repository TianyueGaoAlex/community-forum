package com.tianyuegao.community_forum.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tianyuegao.community_forum.dto.CreatePostRequest;
import com.tianyuegao.community_forum.dto.PostResponse;
import com.tianyuegao.community_forum.dto.UpdatePostRequest;
import com.tianyuegao.community_forum.entity.Post;
import com.tianyuegao.community_forum.service.PostService;
import com.tianyuegao.community_forum.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PostController {
    
    private final PostService postService;
    private final JwtUtil jwtUtil;
    
    // 创建帖子（需要登录）
    @PostMapping
    public ResponseEntity<?> createPost(@RequestBody CreatePostRequest request,
                                       Authentication authentication) {
        try {
            // 从Spring Security上下文获取当前用户名
            String username = authentication.getName();
            
            Post post = postService.createPost(request.getTitle(), 
                                              request.getContent(), 
                                              username);
            
            PostResponse response = new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor().getUsername(),
                post.getCreatedAt()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 获取所有帖子（公开，不需要登录）
    @GetMapping
    public ResponseEntity<?> getAllPosts() {
        try {
            List<Post> posts = postService.getAllPosts();
            
            List<PostResponse> responses = posts.stream()
                .map(post -> new PostResponse(
                    post.getId(),
                    post.getTitle(),
                    post.getContent(),
                    post.getAuthor().getUsername(),
                    post.getCreatedAt()
                ))
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 获取单个帖子详情（公开，不需要登录）
    @GetMapping("/{id}")
    public ResponseEntity<?> getPostById(@PathVariable Long id) {
        try {
            Post post = postService.getPostById(id);
            
            PostResponse response = new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor().getUsername(),
                post.getCreatedAt()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 获取某个用户的所有帖子（公开）
    @GetMapping("/user/{username}")
    public ResponseEntity<?> getPostsByUsername(@PathVariable String username) {
        try {
            List<Post> posts = postService.getPostsByUsername(username);
            
            List<PostResponse> responses = posts.stream()
                .map(post -> new PostResponse(
                    post.getId(),
                    post.getTitle(),
                    post.getContent(),
                    post.getAuthor().getUsername(),
                    post.getCreatedAt()
                ))
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 更新帖子（需要登录且是作者本人）
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id,
                                       @RequestBody UpdatePostRequest request,
                                       Authentication authentication) {
        try {
            String username = authentication.getName();
            
            Post post = postService.updatePost(id, 
                                              request.getTitle(), 
                                              request.getContent(), 
                                              username);
            
            PostResponse response = new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor().getUsername(),
                post.getCreatedAt()
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // 删除帖子（需要登录且是作者本人）
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id,
                                       Authentication authentication) {
        try {
            String username = authentication.getName();
            postService.deletePost(id, username);
            return ResponseEntity.ok("帖子删除成功");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}