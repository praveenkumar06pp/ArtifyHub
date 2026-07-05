package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ArtworkLike;

@Repository
public interface ArtworkLikeRepository extends JpaRepository<ArtworkLike, Long> {

    Optional<ArtworkLike> findByAccountIdAndArtworkId(Long accountId,
                                                      Long artworkId);

    long countByArtworkId(Long artworkId);

}