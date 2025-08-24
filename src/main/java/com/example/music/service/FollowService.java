package com.example.music.service;

public interface FollowService {
    void followArtist(Long artistId);
    void unfollowArtist(Long artistId);
    Long getFollowersCount(Long artistId);
}
