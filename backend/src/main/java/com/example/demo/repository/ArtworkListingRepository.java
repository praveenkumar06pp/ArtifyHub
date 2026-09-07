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

    @Query("SELECT a FROM ArtworkListing a WHERE " +
           "(:keyword IS NULL OR LOWER(a.title) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%')) " +
           "OR LOWER(a.description) LIKE LOWER(CONCAT('%', CAST(:keyword AS string), '%'))) " +
           "AND (:category IS NULL OR a.category = :category) " +
           "AND (:minPrice IS NULL OR a.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR a.price <= :maxPrice) " +
           "ORDER BY a.createdAt DESC")
    List<ArtworkListing> searchArtworks(@Param("keyword") String keyword,
                                         @Param("category") String category,
                                         @Param("minPrice") BigDecimal minPrice,
                                         @Param("maxPrice") BigDecimal maxPrice);

    @Query("SELECT a FROM ArtworkListing a ORDER BY a.viewCount DESC")
    List<ArtworkListing> findTrending();

    @Query("SELECT a FROM ArtworkListing a ORDER BY a.likeCount DESC")
    List<ArtworkListing> findTopByLikes();
}