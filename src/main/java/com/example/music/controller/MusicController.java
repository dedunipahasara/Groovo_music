package com.example.music.controller;

import com.example.music.dto.MusicUploadRequest;
import com.example.music.service.MusicService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import com.example.music.entity.Music;

@RestController
@RequestMapping("/api/music")
@RequiredArgsConstructor
public class MusicController {

    private final MusicService musicService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping(
            value = "/upload",
            consumes = { MediaType.MULTIPART_FORM_DATA_VALUE }
    )
    public ResponseEntity<String> uploadMusic(@RequestPart("music") String musicJson,
                                              @RequestPart("file") MultipartFile file,
                                              @RequestPart("image") MultipartFile image) throws JsonProcessingException {
        // Convert JSON string to DTO
        MusicUploadRequest request = objectMapper.readValue(musicJson, MusicUploadRequest.class);

        musicService.uploadMusic(request, file, image);
        return ResponseEntity.ok("Music uploaded successfully!");
    }

    @PutMapping("/{musicId}")
    public ResponseEntity<String> editMusic(@PathVariable Long musicId,
                                            @RequestBody MusicUploadRequest request) {
        musicService.editMusic(musicId, request);
        return ResponseEntity.ok("Music updated successfully");
    }

    @DeleteMapping("/{musicId}")
    public ResponseEntity<String> deleteMusic(@PathVariable Long musicId) {
        musicService.deleteMusic(musicId);
        return ResponseEntity.ok("Music deleted successfully");
    }

    @GetMapping("/explore")
    public ResponseEntity<List<Music>> exploreMusic(@RequestParam(required = false) String category) {
        return ResponseEntity.ok(musicService.getMusicByCategory(category));
    }
}
