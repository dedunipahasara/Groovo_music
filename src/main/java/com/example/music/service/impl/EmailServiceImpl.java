package com.example.music.service.impl;

import com.example.music.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements com.example.music.service.EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendWelcomeEmail(String to, String fullName, String verificationCode) {
        String subject = "Welcome to MusicApp - Verify Your Email";
        String text = "Hi " + fullName + ",\n\n" +
                "Welcome to MusicApp! 🎶\n\n" +
                "Please verify your account using the code below:\n\n" +
                verificationCode + "\n\n" +
                "This code will expire in 24 hours.\n\n" +
                "Thanks,\nMusicApp Team";

        sendEmail(to, subject, text);
    }

    @Override
    public void sendVerificationEmail(String to, String verificationCode) {
        String subject = "MusicApp - Email Verification Code";
        String text = "Here is your verification code: " + verificationCode + "\n\n" +
                "This code will expire in 24 hours.";

        sendEmail(to, subject, text);
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}

