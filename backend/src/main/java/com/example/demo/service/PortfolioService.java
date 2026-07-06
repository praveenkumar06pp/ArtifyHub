package com.example.demo.service;

import com.example.demo.dto.PortfolioStatsDto;
import com.example.demo.dto.PortfolioUpdateDto;
import com.example.demo.entity.ArtistPortfolio;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ArtTransactionRepository;
import com.example.demo.repository.ArtistPortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final ArtistPortfolioRepository portfolioRepository;
    private final ArtTransactionRepository transactionRepository;

    public ArtistPortfolio getMyPortfolio(Long accountId) {
        return portfolioRepository.findByAccountId(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist portfolio not found"));
    }

    @Transactional
    public ArtistPortfolio updatePortfolio(Long accountId, PortfolioUpdateDto dto) {
        ArtistPortfolio portfolio = getMyPortfolio(accountId);

        if (dto.getBiography() != null) {
            portfolio.setBiography(dto.getBiography());
        }
        if (dto.getPortfolioUrl() != null) {
            portfolio.setPortfolioUrl(dto.getPortfolioUrl());
        }

        return portfolioRepository.save(portfolio);
    }

    @Transactional(readOnly = true)
    public PortfolioStatsDto getPortfolioStats(Long accountId) {
        ArtistPortfolio portfolio = getMyPortfolio(accountId);

        BigDecimal totalSalesVolume = transactionRepository.calculateTotalSalesForPortfolio(portfolio.getId());
        if (totalSalesVolume == null) {
            totalSalesVolume = BigDecimal.ZERO;
        }

        int totalArtworks = portfolio.getArtworks() != null ? portfolio.getArtworks().size() : 0;

        return new PortfolioStatsDto(totalSalesVolume, totalArtworks);
    }
}