package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Artworkcomment;

@Repository
public interface ArtworkcommentRepository extends JpaRepository<Artworkcomment, Long> {

    List<Artworkcomment> findByArtworkId(Long artworkId);

}