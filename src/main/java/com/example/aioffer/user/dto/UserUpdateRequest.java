package com.example.aioffer.user.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {
    private String phone;
    private String avatarUrl;
}
