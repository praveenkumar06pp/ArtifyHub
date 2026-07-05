package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ArtworkListing;

@Repository
public interface ArtworkListingRepository extends JpaRepository<ArtworkListing, Long> {

    List<ArtworkListing> findByAvailabilityStatus(String availabilityStatus);

    List<ArtworkListing> findByPortfolioId(Long portfolioId);

    List<ArtworkListing> findByCategoryIgnoreCase(String category);

    List<ArtworkListing> findByTitleContainingIgnoreCase(String keyword);

    @Query("""
            SELECT a
            FROM ArtworkListing a
            WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(a.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(a.tags) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    List<ArtworkListing> searchArtworks(String keyword);

    @Query("""
            SELECT a
            FROM ArtworkListing a
            ORDER BY a.likeCount DESC,
                     a.viewCount DESC
            """)
    List<ArtworkListing> findTrendingArtworks();

}