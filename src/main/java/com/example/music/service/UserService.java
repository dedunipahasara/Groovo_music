package com.example.music.service;

import com.example.music.dto.UserProfileRequest;

public interface UserService {
    void updateProfile(UserProfileRequest request);
    void changeRole(String newRole);
    void changePassword(String oldPassword, String newPassword);
    void deleteUser(String username);
}

