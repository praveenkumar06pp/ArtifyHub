package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.security.core.Authentication;

import com.example.demo.dto.ArtworkCreateDto;
import com.example.demo.dto.ArtworkListingDto;

public interface ArtworkMarketplaceService {

    ArtworkListingDto createListing(Authentication authentication,
                                    ArtworkCreateDto dto);

    List<ArtworkListingDto> exploreMarketplace(String category);

    String toggleLike(Authentication authentication,
                      Long artworkId);

    String updateStatus(Authentication authentication,
                        Long artworkId,
                        String status);

    String recordView(Long artworkId);

    List<ArtworkListingDto> search(String keyword,
                                   String category,
                                   BigDecimal minPrice,
                                   BigDecimal maxPrice);

    List<ArtworkListingDto> getTrending();

}