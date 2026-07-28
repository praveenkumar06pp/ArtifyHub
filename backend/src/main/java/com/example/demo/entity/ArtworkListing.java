// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import org.hibernate.annotations.CreationTimestamp;

// import java.math.BigDecimal;
// import java.time.LocalDateTime;
// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artwork_listing")
// public class ArtworkListing {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "portfolio_id", nullable = false)
//     private ArtistPortfolio portfolio;

//     @Column(nullable = false)
//     private String title;

//     @Column(columnDefinition = "TEXT")
//     private String description;

//     @Column(nullable = false)
//     private BigDecimal price;

//     @Column(name = "media_url", nullable = false, length = 500)
//     private String mediaUrl;

//     @Column(name = "availability_status", nullable = false)
//     @Builder.Default
//     private String availabilityStatus = "AVAILABLE";

//     @Column(nullable = true)
//     private String category;

//     @Column(length = 500)
//     private String tags;

//     @Column(name = "like_count", nullable = false)
//     @Builder.Default
//     private Integer likeCount = 0;

//     @Column(name = "view_count", nullable = false)
//     @Builder.Default
//     private Integer viewCount = 0;

//     @Column(name = "is_featured", nullable = false)
//     @Builder.Default
//     private Boolean isFeatured = false;

//     @Version
//     private Long version;

//     @CreationTimestamp
//     @Column(name = "created_at", nullable = false, updatable = false)
//     private LocalDateTime createdAt;

//     @OneToOne(mappedBy = "artwork", fetch = FetchType.LAZY)
//     private ArtTransaction transaction;

//     @OneToMany(mappedBy = "artwork", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtworkLike> likes;
// }

package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "artwork_listing")
public class ArtworkListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id", nullable = false)
    private ArtistPortfolio portfolio;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "media_url", nullable = false, length = 500)
    private String mediaUrl;

    @Column(name = "availability_status", nullable = false)
    @Builder.Default
    private String availabilityStatus = "AVAILABLE";

    @Column(nullable = true)
    private String category;

    @Column(length = 500)
    private String tags;

    @Column(name = "like_count", nullable = false)
    @Builder.Default
    private Integer likeCount = 0;

    @Column(name = "view_count", nullable = false)
    @Builder.Default
    private Integer viewCount = 0;

    @Column(name = "is_featured", nullable = false)
    @Builder.Default
    private Boolean isFeatured = false;

    @Version
    private Long version;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @JsonIgnore
    @OneToOne(mappedBy = "artwork", fetch = FetchType.LAZY)
    private ArtTransaction transaction;

    @JsonIgnore
    @OneToMany(mappedBy = "artwork", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ArtworkLike> likes;
}