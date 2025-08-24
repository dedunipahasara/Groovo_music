package com.example.music.dto;

import lombok.Data;

@Data
public class MusicUploadRequest {
    private String title;
    private String description;
    private String albumName; // optional
    private String category;
}
