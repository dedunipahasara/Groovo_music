package com.example.music.repository;

import com.example.music.entity.Music;
import com.example.music.entity.Reaction;
import com.example.music.entity.ReactionType;
import com.example.music.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReactionRepository extends JpaRepository<Reaction, Long> {
    Long countByMusicAndType(Music music, ReactionType type);
    Optional<Reaction> findByUserAndMusic(User user, Music music);
}
