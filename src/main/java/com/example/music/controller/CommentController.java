package com.example.music.controller;

import com.example.music.dto.CommentRequest;
import com.example.music.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/{musicId}")
    public ResponseEntity<String> addComment(@PathVariable Long musicId, @RequestBody CommentRequest request) {
        commentService.addComment(musicId, request);
        return ResponseEntity.ok("Comment added successfully");
    }

    @PutMapping("/{commentId}")
    public ResponseEntity<String> editComment(@PathVariable Long commentId, @RequestBody CommentRequest request) {
        commentService.editComment(commentId, request);
        return ResponseEntity.ok("Comment updated successfully");
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.ok("Comment deleted successfully");
    }
}
