package com.example.music.service;

import com.example.music.dto.CommentRequest;

public interface CommentService {
    void addComment(Long musicId, CommentRequest request);
    void editComment(Long commentId, CommentRequest request);
    void deleteComment(Long commentId);
}
