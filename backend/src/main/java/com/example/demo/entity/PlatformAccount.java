// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import org.hibernate.annotations.CreationTimestamp;

// import java.time.LocalDateTime;
// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "platform_account")
// public class PlatformAccount {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(nullable = false, unique = true)
//     private String email;

//     @Column(nullable = true)
//     private String username;

//     @Column(name = "password_hash", nullable = false)
//     private String passwordHash;

//     @Column(nullable = false)
//     private String role;

//     @Column(name = "avatar_url", nullable = true)
//     private String avatarUrl;

//     @Column(name = "is_active", nullable = false)
//     @Builder.Default
//     private Boolean isActive = true;

//     @CreationTimestamp
//     @Column(name = "created_at", nullable = false, updatable = false)
//     private LocalDateTime createdAt;

//     @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private ArtistPortfolio artistPortfolio;

//     @OneToMany(mappedBy = "collector", fetch = FetchType.LAZY)
//     private List<ArtTransaction> transactions;

//     @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
//     private List<ArtworkLike> likes;

//     @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
//     private List<Wishlistitem> wishlistItems;

//     @OneToMany(mappedBy = "follower", fetch = FetchType.LAZY)
//     private List<ArtistFollow> follows;
// }

package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "platform_account")
public class PlatformAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = true)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String role;

    @Column(name = "avatar_url", nullable = true)
    private String avatarUrl;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @OneToOne(mappedBy = "account", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private ArtistPortfolio artistPortfolio;

    @JsonIgnore
    @OneToMany(mappedBy = "collector", fetch = FetchType.LAZY)
    private List<ArtTransaction> transactions;

    @JsonIgnore
    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    private List<ArtworkLike> likes;

    @JsonIgnore
    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    private List<Wishlistitem> wishlistItems;

    @JsonIgnore
    @OneToMany(mappedBy = "follower", fetch = FetchType.LAZY)
    private List<ArtistFollow> follows;
}