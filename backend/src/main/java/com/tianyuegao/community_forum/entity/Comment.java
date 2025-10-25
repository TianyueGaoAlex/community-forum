package com.tianyuegao.community_forum.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content; // 评论内容

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post; // 评论属于哪个帖子

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // 评论者
}
