package com.tianyuegao.community_forum.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tianyuegao.community_forum.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    // 查找某个帖子的所有评论
    List<Comment> findByPostId(Long postId);
    
    // 查找某个用户的所有评论
    List<Comment> findByUserUsername(String username);
}