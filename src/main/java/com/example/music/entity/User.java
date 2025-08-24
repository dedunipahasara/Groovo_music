package com.example.music.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String username;
    private String email;
    private String password;
    private String bio;
    private String profilePhoto;
    private boolean verified;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL)
    private List<Music> uploadedMusic;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Reaction> reactions;
}
