package com.tianyuegao.community_forum.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tianyuegao.community_forum.entity.Post;
import com.tianyuegao.community_forum.entity.User;
import com.tianyuegao.community_forum.repository.PostRepository;
import com.tianyuegao.community_forum.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {
    
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    
    // 创建帖子
    @Transactional
    public Post createPost(String title, String content, String username) {
        // 查找作者
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        // 创建帖子
        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setAuthor(author);
        
        return postRepository.save(post);
    }
    
    // 获取所有帖子（按时间倒序）
    public List<Post> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }
    
    // 获取单个帖子
    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
    }
    
    // 获取某个用户的所有帖子
    public List<Post> getPostsByUsername(String username) {
        return postRepository.findByAuthorUsername(username);
    }
    
    // 更新帖子
    @Transactional
    public Post updatePost(Long postId, String title, String content, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        // 检查是否是作者本人
        if (!post.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("无权修改此帖子");
        }
        
        post.setTitle(title);
        post.setContent(content);
        
        return postRepository.save(post);
    }
    
    // 删除帖子
    @Transactional
    public void deletePost(Long postId, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        // 检查是否是作者本人
        if (!post.getAuthor().getUsername().equals(username)) {
            throw new RuntimeException("无权删除此帖子");
        }
        
        postRepository.delete(post);
    }
}