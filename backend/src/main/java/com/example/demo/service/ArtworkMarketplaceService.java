package com.example.demo.service;

import com.example.demo.dto.ArtworkCreateDto;
import com.example.demo.dto.ArtworkListingDto;
import com.example.demo.entity.ArtistPortfolio;
import com.example.demo.entity.ArtworkLike;
import com.example.demo.entity.ArtworkListing;
import com.example.demo.entity.PlatformAccount;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ArtworkLikeRepository;
import com.example.demo.repository.ArtworkListingRepository;
import com.example.demo.repository.PlatformAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtworkMarketplaceService {

    private final ArtworkListingRepository artworkRepository;
    private final ArtworkLikeRepository likeRepository;
    private final PlatformAccountRepository platformAccountRepository;
    private final PortfolioService portfolioService;

    @Transactional
    public ArtworkListingDto createListing(Long accountId, ArtworkCreateDto dto) {
        ArtistPortfolio portfolio = portfolioService.getMyPortfolio(accountId);

        ArtworkListing artwork = ArtworkListing.builder()
                .portfolio(portfolio)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .mediaUrl(dto.getMediaUrl())
                .category(dto.getCategory())
                .tags(dto.getTags())
                .availabilityStatus(ArtworkListing.AvailabilityStatus.AVAILABLE)
                .likeCount(0)
                .viewCount(0)
                .isFeatured(false)
                .build();

        artwork = artworkRepository.save(artwork);
        return mapToDto(artwork);
    }

    @Transactional(readOnly = true)
    public List<ArtworkListingDto> exploreMarketplace(String status) {
        List<ArtworkListing> listings;
        if (status != null) {
            ArtworkListing.AvailabilityStatus statusEnum =
                    ArtworkListing.AvailabilityStatus.valueOf(status.toUpperCase());
            listings = artworkRepository.findByAvailabilityStatusOrderByCreatedAtDesc(statusEnum);
        } else {
            listings = artworkRepository.findAllByOrderByCreatedAtDesc().stream()
                    .filter(a -> a.getAvailabilityStatus() != ArtworkListing.AvailabilityStatus.HIDDEN)
                    .collect(Collectors.toList());
        }
        return listings.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ArtworkListingDto> searchArtworks(String keyword, String category, BigDecimal minPrice, BigDecimal maxPrice) {
        return artworkRepository.searchArtworks(keyword, category, minPrice, maxPrice).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ArtworkListingDto> getTrending() {
        return artworkRepository.findTrending().stream()
                .limit(20)
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ArtworkListingDto> getMostLiked() {
        return artworkRepository.findTopByLikes().stream()
                .limit(20)
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public ArtworkListingDto updateStatus(Long accountId, Long listingId, String newStatus, String role) {
        ArtworkListing artwork = artworkRepository.findById(listingId)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));

        if (!"PLATFORM_CURATOR".equals(role)) {
            ArtistPortfolio portfolio = portfolioService.getMyPortfolio(accountId);
            if (!artwork.getPortfolio().getId().equals(portfolio.getId())) {
                throw new BusinessValidationException("You do not own this artwork");
            }
        }

        artwork.setAvailabilityStatus(ArtworkListing.AvailabilityStatus.valueOf(newStatus.toUpperCase()));
        artwork = artworkRepository.save(artwork);
        return mapToDto(artwork);
    }

    @Transactional
    public ArtworkListingDto recordView(Long artworkId) {
        ArtworkListing artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));

        artwork.setViewCount(artwork.getViewCount() + 1);
        artwork = artworkRepository.save(artwork);
        return mapToDto(artwork);
    }

    @Transactional(readOnly = true)
    public List<ArtworkListingDto> getMyListings(Long accountId) {
        ArtistPortfolio portfolio = portfolioService.getMyPortfolio(accountId);
        return artworkRepository.findByPortfolioIdOrderByCreatedAtDesc(portfolio.getId())
            .stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Transactional
    public ArtworkListingDto toggleLike(Long accountId, Long artworkId) {
        ArtworkListing artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));

        boolean exists = likeRepository.existsByAccountIdAndArtworkId(accountId, artworkId);

        if (exists) {
            likeRepository.deleteByAccountIdAndArtworkId(accountId, artworkId);
            artwork.setLikeCount(Math.max(0, artwork.getLikeCount() - 1));
        } else {
            PlatformAccount account = platformAccountRepository.findById(accountId)
                    .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

            ArtworkLike like = ArtworkLike.builder()
                    .account(account)
                    .artwork(artwork)
                    .build();
            likeRepository.save(like);
            artwork.setLikeCount(artwork.getLikeCount() + 1);
        }

        artwork = artworkRepository.save(artwork);
        return mapToDto(artwork);
    }

    public ArtworkListingDto mapToDto(ArtworkListing artwork) {
        ArtistPortfolio portfolio = artwork.getPortfolio();
        PlatformAccount account = portfolio != null ? portfolio.getAccount() : null;

        Long artistId = account != null ? account.getId() : null;
        String artistName = account != null
                ? (account.getUsername() != null ? account.getUsername() : account.getEmail())
                : null;
        String artistEmail = account != null ? account.getEmail() : null;

        return ArtworkListingDto.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .price(artwork.getPrice())
                .mediaUrl(artwork.getMediaUrl())
                .availabilityStatus(artwork.getAvailabilityStatus() != null ? artwork.getAvailabilityStatus().name() : null)
                .category(artwork.getCategory())
                .tags(artwork.getTags())
                .likeCount(artwork.getLikeCount())
                .viewCount(artwork.getViewCount())
                .isFeatured(artwork.getIsFeatured())
                .createdAt(artwork.getCreatedAt())
                .artistId(artistId)
                .artistName(artistName)
                .artistEmail(artistEmail)
                .build();
    }
}