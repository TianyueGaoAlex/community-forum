package com.tianyuegao.community_forum.dto;

import lombok.Data;

@Data
public class CreatePostRequest {
    private String title;
    private String content;
}