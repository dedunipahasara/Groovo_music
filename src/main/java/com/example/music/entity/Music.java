package com.example.music.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "music")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Music {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String albumName;
    private String category;

    private String musicFileUrl;
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private User artist;

    @OneToMany(mappedBy = "music", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "music", cascade = CascadeType.ALL)
    private List<Reaction> reactions;


    @ManyToOne
@JoinColumn(name = "album_id")
private Album album;   // optional album

}
