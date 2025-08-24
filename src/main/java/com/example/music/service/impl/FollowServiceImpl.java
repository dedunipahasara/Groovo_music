package com.example.music.service.impl;

import com.example.music.entity.Follow;
import com.example.music.entity.User;
import com.example.music.repository.FollowRepository;
import com.example.music.repository.UserRepository;
import com.example.music.service.FollowService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FollowServiceImpl implements FollowService {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void followArtist(Long artistId) {
        User user = getCurrentUser();
        User artist = userRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        if(followRepository.findByFollowerAndArtist(user, artist).isPresent())
            throw new RuntimeException("Already following");

        Follow follow = Follow.builder().follower(user).artist(artist).build();
        followRepository.save(follow);
    }

    @Override
    public void unfollowArtist(Long artistId) {
        User user = getCurrentUser();
        User artist = userRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        Follow follow = followRepository.findByFollowerAndArtist(user, artist)
                .orElseThrow(() -> new RuntimeException("Not following"));
        followRepository.delete(follow);
    }

    @Override
    public Long getFollowersCount(Long artistId) {
        User artist = userRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));
        return followRepository.countByArtist(artist);
    }
}
