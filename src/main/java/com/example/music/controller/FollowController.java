package com.example.music.controller;

import com.example.music.service.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/follow")
@RequiredArgsConstructor
public class FollowController {

    private final FollowService followService;

    @PostMapping("/{artistId}")
    public ResponseEntity<String> followArtist(@PathVariable Long artistId) {
        followService.followArtist(artistId);
        return ResponseEntity.ok("Artist followed successfully");
    }

    @DeleteMapping("/{artistId}")
    public ResponseEntity<String> unfollowArtist(@PathVariable Long artistId) {
        followService.unfollowArtist(artistId);
        return ResponseEntity.ok("Artist unfollowed successfully");
    }

    @GetMapping("/{artistId}/count")
    public ResponseEntity<Long> getFollowersCount(@PathVariable Long artistId) {
        return ResponseEntity.ok(followService.getFollowersCount(artistId));
    }
}
