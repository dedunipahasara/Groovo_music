package com.example.music.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "albums")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;           // Album name
    private String description;    // Optional description
    private String coverImageUrl;  // Album cover image

    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private User artist;           // Artist who created the album

    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Music> songs;     // All songs in this album
}

