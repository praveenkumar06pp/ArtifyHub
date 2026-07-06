package com.example.demo.repository;

import com.example.demo.entity.Artworkcomment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArtworkcommentRepository extends JpaRepository<Artworkcomment, Long> {

    List<Artworkcomment> findByArtworkIdOrderByCreatedAtDesc(Long artworkId);

    long countByArtworkId(Long artworkId);
}