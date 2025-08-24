package com.example.music.controller;

import com.example.music.dto.ReactionRequest;
import com.example.music.service.ReactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reactions")
@RequiredArgsConstructor
public class ReactionController {

    private final ReactionService reactionService;

    @PostMapping("/{musicId}")
    public ResponseEntity<String> addReaction(@PathVariable Long musicId, @RequestBody ReactionRequest request) {
        reactionService.react(musicId, request);
        return ResponseEntity.ok("Reaction added successfully");
    }

    @GetMapping("/{musicId}/counts")
    public ResponseEntity<Map<String, Long>> getCounts(@PathVariable Long musicId) {
        return ResponseEntity.ok(reactionService.getReactionAndCommentCount(musicId));
    }
}
