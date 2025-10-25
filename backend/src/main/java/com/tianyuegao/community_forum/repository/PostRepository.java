package com.tianyuegao.community_forum.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tianyuegao.community_forum.entity.Post;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    // 查找某个用户的所有帖子
    List<Post> findByAuthorUsername(String username);
    
    // 按创建时间倒序查找所有帖子
    List<Post> findAllByOrderByCreatedAtDesc();
}