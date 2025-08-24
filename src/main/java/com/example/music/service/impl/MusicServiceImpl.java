package com.example.music.service.impl;

import com.example.music.dto.MusicUploadRequest;
import com.example.music.entity.Music;
import com.example.music.entity.User;
import com.example.music.repository.MusicRepository;
import com.example.music.repository.UserRepository;
import com.example.music.service.MusicService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicServiceImpl implements MusicService {

    private final MusicRepository musicRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void uploadMusic(MusicUploadRequest request, MultipartFile musicFile, MultipartFile imageFile) {
        User artist = getCurrentUser();
        if (!artist.getRole().name().equals("ARTIST")) {
            throw new RuntimeException("Only artists can upload music");
        }

        // TODO: save files to storage and get URLs
        String musicUrl = "music-storage-url";
        String imageUrl = "image-storage-url";

        Music music = Music.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .albumName(request.getAlbumName())
                .category(request.getCategory())
                .artist(artist)
                .musicFileUrl(musicUrl)
                .imageUrl(imageUrl)
                .build();
        musicRepository.save(music);
    }

    @Override
    public void editMusic(Long musicId, MusicUploadRequest request) {
        User artist = getCurrentUser();
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new RuntimeException("Music not found"));
        if (!music.getArtist().getId().equals(artist.getId())) {
            throw new RuntimeException("You can edit only your music");
        }

        music.setTitle(request.getTitle());
        music.setDescription(request.getDescription());
        music.setAlbumName(request.getAlbumName());
        music.setCategory(request.getCategory());
        musicRepository.save(music);
    }

    @Override
    public void deleteMusic(Long musicId) {
        User artist = getCurrentUser();
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new RuntimeException("Music not found"));
        if (!music.getArtist().getId().equals(artist.getId())) {
            throw new RuntimeException("You can delete only your music");
        }

        musicRepository.delete(music);
    }

    @Override
    public List<Music> getMusicByCategory(String category) {
        if (category == null || category.isEmpty()) return musicRepository.findAll();
        return musicRepository.findByCategory(category);
    }
}
