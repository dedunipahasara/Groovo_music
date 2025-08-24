package com.example.music.service;

public interface EmailService {
    void sendWelcomeEmail(String to, String fullName, String verificationCode);
    void sendVerificationEmail(String to, String verificationCode);
}
