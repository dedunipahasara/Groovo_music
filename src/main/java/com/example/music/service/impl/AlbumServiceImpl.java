package com.example.music.service.impl;

import com.example.music.entity.Album;
import com.example.music.repository.AlbumRepository;
import com.example.music.service.AlbumService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumServiceImpl(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    @Override
    public Album createAlbum(Album album) {
        return albumRepository.save(album);
    }

    @Override
    public Album updateAlbum(Long id, Album album) {
        return albumRepository.findById(id)
                .map(existing -> {
                    existing.setName(album.getName());
                    existing.setDescription(album.getDescription());
                    existing.setCoverImageUrl(album.getCoverImageUrl());
                    existing.setArtist(album.getArtist());
                    return albumRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Album not found with id " + id));
    }

    @Override
    public void deleteAlbum(Long id) {
        if (!albumRepository.existsById(id)) {
            throw new RuntimeException("Album not found with id " + id);
        }
        albumRepository.deleteById(id);
    }

    @Override
    public Optional<Album> getAlbumById(Long id) {
        return albumRepository.findById(id);
    }

    @Override
    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }
}
