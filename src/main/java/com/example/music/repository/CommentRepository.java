package com.example.music.repository;

import com.example.music.entity.Comment;
import com.example.music.entity.Music;
import com.example.music.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByMusic(Music music);
    List<Comment> findByUser(User user);
}
