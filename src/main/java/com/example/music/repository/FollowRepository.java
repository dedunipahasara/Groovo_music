package com.example.music.repository;

import com.example.music.entity.Follow;
import com.example.music.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {
    Long countByArtist(User artist);
    Optional<Follow> findByFollowerAndArtist(User follower, User artist);
}
