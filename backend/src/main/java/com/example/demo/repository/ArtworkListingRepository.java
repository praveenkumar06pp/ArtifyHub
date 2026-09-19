package com.example.demo.repository;

import com.example.demo.entity.ArtworkListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ArtworkListingRepository extends JpaRepository<ArtworkListing, Long> {

    List<ArtworkListing> findByAvailabilityStatusOrderByCreatedAtDesc(ArtworkListing.AvailabilityStatus status);

    List<ArtworkListing> findAllByOrderByCreatedAtDesc();

    List<ArtworkListing> findByPortfolioIdOrderByCreatedAtDesc(Long portfolioId);

    // ✅ FIXED: switched to nativeQuery = true to bypass a Hibernate 6.4.4
    // HQL validator bug that rejects LOWER(:param) when the same param is
    // also used in an IS NULL check, even when CAST is applied.
    @Query(value = "SELECT * FROM artwork_listing a WHERE " +
           "(:keyword IS NULL OR LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:category IS NULL OR a.category = :category) " +
           "AND (:minPrice IS NULL OR a.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR a.price <= :maxPrice) " +
           "ORDER BY a.created_at DESC",
           nativeQuery = true)
    List<ArtworkListing> searchArtworks(@Param("keyword") String keyword,
                                         @Param("category") String category,
                                         @Param("minPrice") BigDecimal minPrice,
                                         @Param("maxPrice") BigDecimal maxPrice);

    @Query("SELECT a FROM ArtworkListing a ORDER BY a.viewCount DESC")
    List<ArtworkListing> findTrending();

    @Query("SELECT a FROM ArtworkListing a ORDER BY a.likeCount DESC")
    List<ArtworkListing> findTopByLikes();
}