package com.tianyuegao.community_forum.dto;

import lombok.Data;

@Data
public class UpdatePostRequest {
    private String title;
    private String content;
}
