package com.example.music.dto;

import lombok.Data;

@Data
public class ReactionRequest {
    private String type; // "LIKE" or "DISLIKE"
}

