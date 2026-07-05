package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "platform_account")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlatformAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = true)
    private String username;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String role;

    private String avatarUrl;

    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "account",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private ArtistPortfolio artistPortfolio;

    @OneToMany(mappedBy = "collector",
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<ArtTransaction> transactions = new ArrayList<>();

    @OneToMany(mappedBy = "account",
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<ArtworkLike> likes = new ArrayList<>();

    @OneToMany(mappedBy = "account",
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<WishlistItem> wishlistItems = new ArrayList<>();

    @OneToMany(mappedBy = "follower",
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<ArtistFollow> following = new ArrayList<>();
}