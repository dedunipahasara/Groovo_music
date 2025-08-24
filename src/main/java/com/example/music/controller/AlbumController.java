package com.example.music.controller;

import com.example.music.dto.AlbumRequest;
import com.example.music.entity.Album;
import com.example.music.entity.User;
import com.example.music.repository.AlbumRepository;
import com.example.music.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
public class AlbumController {

    private final AlbumRepository albumRepository;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<Album> createAlbum(@RequestBody AlbumRequest request,
                                             @AuthenticationPrincipal User currentUser) {
        if (!currentUser.getRole().name().equals("ARTIST")) {
            return ResponseEntity.status(403).build();
        }

        Album album = Album.builder()
                .name(request.getName())
                .description(request.getDescription())
                .coverImageUrl(request.getCoverImageUrl())
                .artist(currentUser)
                .build();

        return ResponseEntity.ok(albumRepository.save(album));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Album>> myAlbums(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(albumRepository.findByArtist(currentUser));
    }

    @DeleteMapping("/{albumId}")
    public ResponseEntity<Void> deleteAlbum(@PathVariable Long albumId,
                                            @AuthenticationPrincipal User currentUser) {
        return albumRepository.findById(albumId)
                .filter(album -> album.getArtist().getId().equals(currentUser.getId()))
                .map(album -> {
                    albumRepository.delete(album);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.status(403).build());
    }
}
