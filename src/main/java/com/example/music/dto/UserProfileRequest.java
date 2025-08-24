package com.example.music.dto;

import lombok.Data;

@Data
public class UserProfileRequest {
    private String fullName;
    private String bio;
    private String profilePhoto; // URL or base64
}
