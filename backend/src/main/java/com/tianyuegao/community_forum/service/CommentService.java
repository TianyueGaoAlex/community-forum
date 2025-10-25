package com.tianyuegao.community_forum.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tianyuegao.community_forum.entity.Comment;
import com.tianyuegao.community_forum.entity.Post;
import com.tianyuegao.community_forum.entity.User;
import com.tianyuegao.community_forum.repository.CommentRepository;
import com.tianyuegao.community_forum.repository.PostRepository;
import com.tianyuegao.community_forum.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentService {
    
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    
    // 创建评论
    @Transactional
    public Comment createComment(Long postId, String content, String username) {
        // 查找帖子
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        
        // 查找用户
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // 创建评论
        Comment comment = new Comment();
        comment.setContent(content);
        comment.setPost(post);
        comment.setUser(user);
        
        return commentRepository.save(comment);
    }
    
    // 获取某个帖子的所有评论
    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }
    
    // 获取某个用户的所有评论
    public List<Comment> getCommentsByUsername(String username) {
        return commentRepository.findByUserUsername(username);
    }
    
    // 更新评论
    @Transactional
    public Comment updateComment(Long commentId, String content, String username) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        
        // 检查是否是评论者本人
        if (!comment.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized to update this comment");
        }
        
        comment.setContent(content);
        return commentRepository.save(comment);
    }
    
    // 删除评论
    @Transactional
    public void deleteComment(Long commentId, String username) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        
        // 检查是否是评论者本人
        if (!comment.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized to delete this comment");
        }
        
        commentRepository.delete(comment);
    }
}