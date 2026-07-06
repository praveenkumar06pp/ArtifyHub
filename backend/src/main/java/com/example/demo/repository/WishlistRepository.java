package com.example.demo.repository;

import com.example.demo.entity.Wishlistitem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlistitem, Long> {

    List<Wishlistitem> findByAccountId(Long accountId);

    Optional<Wishlistitem> findByAccountIdAndArtworkId(Long accountId, Long artworkId);

    boolean existsByAccountIdAndArtworkId(Long accountId, Long artworkId);

    void deleteByAccountIdAndArtworkId(Long accountId, Long artworkId);
}