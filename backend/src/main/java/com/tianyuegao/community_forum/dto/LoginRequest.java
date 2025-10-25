package com.tianyuegao.community_forum.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}