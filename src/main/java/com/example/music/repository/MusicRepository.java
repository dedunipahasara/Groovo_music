package com.example.music.repository;

import com.example.music.entity.Music;
import com.example.music.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MusicRepository extends JpaRepository<Music, Long> {
    List<Music> findByCategory(String category);
    List<Music> findByArtist(User artist);
}

