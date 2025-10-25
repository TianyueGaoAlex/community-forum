package com.tianyuegao.community_forum.dto;

import lombok.Data;

@Data
public class CreateCommentRequest {
    private Long postId;
    private String content;
}
