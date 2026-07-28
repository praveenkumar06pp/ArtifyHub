// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// import java.math.BigDecimal;
// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artist_portfolio")
// public class ArtistPortfolio {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @OneToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "account_id", nullable = false)
//     private PlatformAccount account;

//     @Column(name = "biography", columnDefinition = "TEXT")
//     private String biography;

//     @Column(length = 500)
//     private String skills;

//     @Column(name = "portfolio_url", nullable = true)
//     private String portfolioUrl;

//     @Column(name = "instagram_url", nullable = true)
//     private String instagramUrl;

//     @Column(name = "twitter_url", nullable = true)
//     private String twitterUrl;

//     @Column(name = "total_sales_volume", nullable = false)
//     @Builder.Default
//     private BigDecimal totalSalesVolume = BigDecimal.ZERO;

//     @Column(name = "follower_count", nullable = false)
//     @Builder.Default
//     private Integer followerCount = 0;

//     @Column(name = "is_featured", nullable = false)
//     @Builder.Default
//     private Boolean isFeatured = false;

//     @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtworkListing> artworks;

//     @OneToMany(mappedBy = "artistPortfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtistFollow> followers;
// }
package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "artist_portfolio")
public class ArtistPortfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private PlatformAccount account;

    @Column(name = "biography", columnDefinition = "TEXT")
    private String biography;

    @Column(length = 500)
    private String skills;

    @Column(name = "portfolio_url", nullable = true)
    private String portfolioUrl;

    @Column(name = "instagram_url", nullable = true)
    private String instagramUrl;

    @Column(name = "twitter_url", nullable = true)
    private String twitterUrl;

    @Column(name = "total_sales_volume", nullable = false)
    @Builder.Default
    private BigDecimal totalSalesVolume = BigDecimal.ZERO;

    @Column(name = "follower_count", nullable = false)
    @Builder.Default
    private Integer followerCount = 0;

    @Column(name = "is_featured", nullable = false)
    @Builder.Default
    private Boolean isFeatured = false;

    @JsonIgnore
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ArtworkListing> artworks;

    @JsonIgnore
    @OneToMany(mappedBy = "artistPortfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ArtistFollow> followers;
}