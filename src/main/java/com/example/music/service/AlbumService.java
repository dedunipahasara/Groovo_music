package com.example.music.service;

import com.example.music.entity.Album;
import java.util.List;
import java.util.Optional;

public interface AlbumService {
    Album createAlbum(Album album);
    Album updateAlbum(Long id, Album album);
    void deleteAlbum(Long id);
    Optional<Album> getAlbumById(Long id);
    List<Album> getAllAlbums();
}

