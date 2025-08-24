package com.example.music.dto;

import lombok.Data;

@Data
public class AlbumRequest {
    private String name;
    private String description;
    private String coverImageUrl;
}

