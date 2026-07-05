package com.example.demo.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "artist_portfolio")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArtistPortfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id",
            nullable = false,
            unique = true)
    private PlatformAccount account;

    @Column(columnDefinition = "TEXT")
    private String biography;

    @Column(length = 500)
    private String skills;

    @Column(length = 500)
    private String specializations;

    private String portfolioUrl;

    private String websiteUrl;

    private String instagramUrl;

    private String twitterUrl;

    @Column(nullable = false)
    @Builder.Default
    private BigDecimal totalSalesVolume = BigDecimal.ZERO;

    @Column(nullable = false)
    @Builder.Default
    private Integer followerCount = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean isFeatured = false;

    @OneToMany(mappedBy = "portfolio",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<ArtworkListing> artworks = new ArrayList<>();

    @OneToMany(mappedBy = "artistPortfolio",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    @Builder.Default
    private List<ArtistFollow> followers = new ArrayList<>();
}