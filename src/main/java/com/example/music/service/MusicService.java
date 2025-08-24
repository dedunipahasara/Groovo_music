package com.example.music.service;

import com.example.music.dto.MusicUploadRequest;
import com.example.music.entity.Music;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MusicService {
    void uploadMusic(MusicUploadRequest request, MultipartFile musicFile, MultipartFile imageFile);
    void editMusic(Long musicId, MusicUploadRequest request);
    void deleteMusic(Long musicId);
    List<Music> getMusicByCategory(String category);
}
