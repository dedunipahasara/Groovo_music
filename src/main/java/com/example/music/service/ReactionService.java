package com.example.music.service;

import com.example.music.dto.ReactionRequest;

import java.util.Map;

public interface ReactionService {
    void react(Long musicId, ReactionRequest request);
    Map<String, Long> getReactionAndCommentCount(Long musicId);
}
