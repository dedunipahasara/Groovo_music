package com.example.music.service.impl;

import com.example.music.dto.ReactionRequest;
import com.example.music.entity.Music;
import com.example.music.entity.Reaction;
import com.example.music.entity.ReactionType;
import com.example.music.entity.User;
import com.example.music.repository.MusicRepository;
import com.example.music.repository.ReactionRepository;
import com.example.music.repository.UserRepository;
import com.example.music.service.ReactionService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReactionServiceImpl implements ReactionService {

    private final ReactionRepository reactionRepository;
    private final MusicRepository musicRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public void react(Long musicId, ReactionRequest request) {
        User user = getCurrentUser();
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new RuntimeException("Music not found"));

        ReactionType type = ReactionType.valueOf(request.getType().toUpperCase());
        Reaction reaction = reactionRepository.findByUserAndMusic(user, music)
                .orElse(Reaction.builder().user(user).music(music).build());

        reaction.setType(type);
        reactionRepository.save(reaction);
    }

    @Override
    public Map<String, Long> getReactionAndCommentCount(Long musicId) {
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new RuntimeException("Music not found"));

        Long likes = reactionRepository.countByMusicAndType(music, ReactionType.LIKE);
        Long dislikes = reactionRepository.countByMusicAndType(music, ReactionType.DISLIKE);
        Long comments = (long) music.getComments().size();

        Map<String, Long> counts = new HashMap<>();
        counts.put("likes", likes);
        counts.put("dislikes", dislikes);
        counts.put("comments", comments);
        return counts;
    }
}
