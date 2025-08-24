package com.example.music.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String fullName;
    private String username;
    private String email;
    private String password;
    private String role; // "FAN" or "ARTIST"
}
