package com.example.music.service.impl;

import com.example.music.dto.CommentRequest;
import com.example.music.entity.Comment;
import com.example.music.entity.Music;
import com.example.music.entity.User;
import com.example.music.repository.CommentRepository;
import com.example.music.repository.MusicRepository;
import com.example.music.repository.UserRepository;
import com.example.music.service.CommentService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final MusicRepository musicRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void addComment(Long musicId, CommentRequest request) {
        User user = getCurrentUser();
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new RuntimeException("Music not found"));

        Comment comment = Comment.builder()
                .text(request.getText())
                .music(music)
                .user(user)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        commentRepository.save(comment);
    }

    @Override
    public void editComment(Long commentId, CommentRequest request) {
        User user = getCurrentUser();
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if(!comment.getUser().getId().equals(user.getId()))
            throw new RuntimeException("You can edit only your comment");

        comment.setText(request.getText());
        comment.setUpdatedAt(LocalDateTime.now());
        commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long commentId) {
        User user = getCurrentUser();
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if(!comment.getUser().getId().equals(user.getId()))
            throw new RuntimeException("You can delete only your comment");

        commentRepository.delete(comment);
    }
}
