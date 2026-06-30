// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.*;
// import org.hibernate.annotations.CreationTimestamp;

// import java.time.LocalDateTime;
// import java.util.List;

// @Entity
// @Table(name = "platform_account")
// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// public class PlatformAccount {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(unique = true, nullable = false)
//     private String email;

//     private String username;

//     @Column(nullable = false)
//     private String passwordHash;

//     @Column(nullable = false)
//     private String role;

//     private String avatarUrl;

//     @Column(nullable = false)
//     private Boolean isActive = true;

//     @CreationTimestamp
//     @Column(nullable = false, updatable = false)
//     private LocalDateTime createdAt;

//     @OneToOne(mappedBy = "account",
//             cascade = CascadeType.ALL,
//             fetch = FetchType.LAZY)
//     private ArtistPortfolio artistPortfolio;

//     @OneToMany(mappedBy = "collector",
//             fetch = FetchType.LAZY)
//     private List<ArtTransaction> transactions;

//     @OneToMany(mappedBy = "account",
//             fetch = FetchType.LAZY)
//     private List<ArtworkLike> likes;

//     @OneToMany(mappedBy = "account",
//             fetch = FetchType.LAZY)
//     private List<WishlistItem> wishlistItems;

//     @OneToMany(mappedBy = "follower",
//             fetch = FetchType.LAZY)
//     private List<ArtistFollow> follows;
// }