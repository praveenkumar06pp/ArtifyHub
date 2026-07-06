package com.example.demo.controller;

import com.example.demo.dto.ArtworkListingDto;
import com.example.demo.entity.ArtistFollow;
import com.example.demo.entity.ArtistPortfolio;
import com.example.demo.entity.ArtworkListing;
import com.example.demo.entity.PlatformAccount;
import com.example.demo.entity.Wishlistitem;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ArtistFollowRepository;
import com.example.demo.repository.ArtistPortfolioRepository;
import com.example.demo.repository.ArtworkLikeRepository;
import com.example.demo.repository.ArtworkListingRepository;
import com.example.demo.repository.PlatformAccountRepository;
import com.example.demo.repository.WishlistRepository;
import com.example.demo.service.ArtworkMarketplaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/social")
@RequiredArgsConstructor
public class SocialController {

    private final WishlistRepository wishlistRepository;
    private final ArtworkLikeRepository likeRepository;
    private final ArtistFollowRepository followRepository;
    private final ArtistPortfolioRepository artistPortfolioRepository;
    private final ArtworkListingRepository artworkListingRepository;
    private final PlatformAccountRepository platformAccountRepository;
    private final ArtworkMarketplaceService artworkMarketplaceService;

    @GetMapping("/wishlist")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<ArtworkListingDto>> getWishlist(Authentication authentication) {
        Long accountId = (Long) authentication.getPrincipal();

        Map<Long, ArtworkListingDto> deduped = new LinkedHashMap<>();

        wishlistRepository.findByAccountId(accountId).forEach(item -> {
            ArtworkListing artwork = item.getArtwork();
            deduped.put(artwork.getId(), artworkMarketplaceService.mapToDto(artwork));
        });

        likeRepository.findByAccountId(accountId).forEach(like -> {
            ArtworkListing artwork = like.getArtwork();
            deduped.put(artwork.getId(), artworkMarketplaceService.mapToDto(artwork));
        });

        return ResponseEntity.ok(List.copyOf(deduped.values()));
    }

    @PostMapping("/wishlist/{artworkId}")
    @PreAuthorize("isAuthenticated()")
    @Transactional
    public ResponseEntity<Map<String, Object>> toggleWishlist(Authentication authentication,
                                                               @PathVariable Long artworkId) {
        Long accountId = (Long) authentication.getPrincipal();

        boolean inWishlist = wishlistRepository.existsByAccountIdAndArtworkId(accountId, artworkId);
        boolean isLiked = likeRepository.existsByAccountIdAndArtworkId(accountId, artworkId);

        Map<String, Object> response = new LinkedHashMap<>();

        if (inWishlist || isLiked) {
            if (inWishlist) {
                wishlistRepository.deleteByAccountIdAndArtworkId(accountId, artworkId);
            }
            if (isLiked) {
                likeRepository.deleteByAccountIdAndArtworkId(accountId, artworkId);
                ArtworkListing artwork = artworkListingRepository.findById(artworkId)
                        .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));
                artwork.setLikeCount(Math.max(0, artwork.getLikeCount() - 1));
                artworkListingRepository.save(artwork);
            }
            response.put("action", "removed");
        } else {
            ArtworkListing artwork = artworkListingRepository.findById(artworkId)
                    .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));
            PlatformAccount account = platformAccountRepository.findById(accountId)
                    .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

            Wishlistitem item = Wishlistitem.builder()
                    .account(account)
                    .artwork(artwork)
                    .build();
            wishlistRepository.save(item);
            response.put("action", "added");
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/follow/{portfolioId}")
    @PreAuthorize("isAuthenticated()")
    @Transactional
    public ResponseEntity<Map<String, Object>> toggleFollow(Authentication authentication,
                                                             @PathVariable Long portfolioId) {
        Long accountId = (Long) authentication.getPrincipal();

        ArtistPortfolio portfolio = artistPortfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist portfolio not found"));

        Map<String, Object> response = new LinkedHashMap<>();

        boolean exists = followRepository.existsByFollowerIdAndArtistPortfolioId(accountId, portfolioId);

        if (exists) {
            ArtistFollow follow = followRepository.findByFollowerIdAndArtistPortfolioId(accountId, portfolioId)
                    .orElseThrow(() -> new ResourceNotFoundException("Follow relationship not found"));
            followRepository.delete(follow);
            portfolio.setFollowerCount(Math.max(0, portfolio.getFollowerCount() - 1));
            artistPortfolioRepository.save(portfolio);
            response.put("action", "unfollowed");
        } else {
            PlatformAccount account = platformAccountRepository.findById(accountId)
                    .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

            ArtistFollow follow = ArtistFollow.builder()
                    .follower(account)
                    .artistPortfolio(portfolio)
                    .build();
            followRepository.save(follow);
            portfolio.setFollowerCount(portfolio.getFollowerCount() + 1);
            artistPortfolioRepository.save(portfolio);
            response.put("action", "followed");
        }

        response.put("followerCount", portfolio.getFollowerCount());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/follow/{portfolioId}/status")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Map<String, Object>> getFollowStatus(Authentication authentication,
                                                                @PathVariable Long portfolioId) {
        Long accountId = (Long) authentication.getPrincipal();
        boolean isFollowing = followRepository.existsByFollowerIdAndArtistPortfolioId(accountId, portfolioId);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("isFollowing", isFollowing);
        return ResponseEntity.ok(response);
    }
}