package com.example.music.service;

import com.example.music.dto.*;
import com.example.music.entity.User;

public interface AuthService {
    void register(RegisterRequest request);
    void verifyEmail(EmailVerificationRequest request);
    AuthResponse login(LoginRequest request);
}

