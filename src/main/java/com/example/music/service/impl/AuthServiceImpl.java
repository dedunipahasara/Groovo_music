package com.example.music.service.impl;

import com.example.music.dto.*;
import com.example.music.entity.Role;
import com.example.music.entity.User;
import com.example.music.entity.VerificationToken;
import com.example.music.repository.UserRepository;
import com.example.music.repository.VerificationTokenRepository;
import com.example.music.service.AuthService;
import com.example.music.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final VerificationTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final JavaMailSender mailSender;

    @Override
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername()) || userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Username or email already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .fullName(request.getFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.valueOf(request.getRole().toUpperCase())) // ✅ safer
                .verified(false)
                .build();
        userRepository.save(user);

        // create verification token
        String code = UUID.randomUUID().toString();
        VerificationToken token = VerificationToken.builder()
                .token(code)
                .user(user)
                .expiryDate(LocalDateTime.now().plusHours(24))
                .build();
        tokenRepository.save(token);

        // send welcome + verification email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Welcome to Music App - Verify your email");
        message.setText("Hi " + user.getFullName() + ",\n\n" +
                "Welcome! Please verify your email using this code: " + code + "\n\n" +
                "Thanks,\nMusic App Team");
        mailSender.send(message);
    }

    @Override
    public void verifyEmail(EmailVerificationRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        VerificationToken token = tokenRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Verification token not found"));

        if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Verification token expired");
        }
        if (!token.getToken().equals(request.getCode())) {
            throw new RuntimeException("Invalid verification code");
        }

        user.setVerified(true);
        userRepository.save(user);

        tokenRepository.delete(token); // remove token after verification
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsernameOrEmail(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsernameOrEmail())
                .or(() -> userRepository.findByEmail(request.getUsernameOrEmail()))
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isVerified()) {
            throw new RuntimeException("Email not verified");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(token);
    }
}
