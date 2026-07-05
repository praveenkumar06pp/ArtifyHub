package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ArtworkCreateDto;
import com.example.demo.dto.ArtworkListingDto;
import com.example.demo.service.ArtworkMarketplaceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/artworks")
@CrossOrigin(origins = "*")
public class ArtworkController {

    @Autowired
    private ArtworkMarketplaceService artworkService;

    @PostMapping
    @PreAuthorize("hasRole('ARTIST')")
    public ArtworkListingDto createListing(
            Authentication authentication,
            @Valid @RequestBody ArtworkCreateDto dto) {

        return artworkService.createListing(authentication, dto);
    }

    @GetMapping
    public List<ArtworkListingDto> exploreMarketplace(
            @RequestParam(required = false) String category) {

        return artworkService.exploreMarketplace(category);
    }

    @PostMapping("/{id}/like")
    public String toggleLike(
            Authentication authentication,
            @PathVariable Long id) {

        return artworkService.toggleLike(authentication, id);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ARTIST')")
    public String updateStatus(
            Authentication authentication,
            @PathVariable Long id,
            @RequestParam String status) {

        return artworkService.updateStatus(authentication, id, status);
    }

    @PostMapping("/{id}/view")
    public String recordView(@PathVariable Long id) {

        return artworkService.recordView(id);
    }

    @GetMapping("/search")
    public List<ArtworkListingDto> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {

        return artworkService.search(
                keyword,
                category,
                minPrice,
                maxPrice);
    }

    @GetMapping("/trending")
    public List<ArtworkListingDto> getTrending() {

        return artworkService.getTrending();
    }

}