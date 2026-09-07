package com.example.demo.service;

import com.example.demo.dto.TransactionResultDto;
import com.example.demo.entity.ArtTransaction;
import com.example.demo.entity.ArtistPortfolio;
import com.example.demo.entity.ArtworkListing;
import com.example.demo.entity.PlatformAccount;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ArtTransactionRepository;
import com.example.demo.repository.ArtistPortfolioRepository;
import com.example.demo.repository.ArtworkListingRepository;
import com.example.demo.repository.PlatformAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionOrchestrationService {

    private final ArtTransactionRepository transactionRepository;
    private final ArtworkListingRepository artworkRepository;
    private final PlatformAccountRepository platformAccountRepository;
    private final ArtistPortfolioRepository artistPortfolioRepository;

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED, rollbackFor = Exception.class)
    public TransactionResultDto processCheckout(Long collectorId, Long artworkId) {
        PlatformAccount collector = platformAccountRepository.findById(collectorId)
                .orElseThrow(() -> new ResourceNotFoundException("Collector not found"));

        ArtworkListing artwork = artworkRepository.findById(artworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Artwork not found"));

        if (artwork.getAvailabilityStatus() != ArtworkListing.AvailabilityStatus.AVAILABLE) {
            throw new BusinessValidationException("Artwork is no longer available");
        }

        if (artwork.getPortfolio().getAccount().getId().equals(collectorId)) {
            throw new BusinessValidationException("You cannot buy your own artwork");
        }

        artwork.setAvailabilityStatus(ArtworkListing.AvailabilityStatus.SOLD);
        artwork = artworkRepository.save(artwork);

        ArtTransaction transaction = ArtTransaction.builder()
                .collector(collector)
                .artwork(artwork)
                .transactionAmount(artwork.getPrice())
                .status("COMPLETED")
                .build();

        transaction = transactionRepository.save(transaction);

        ArtistPortfolio portfolio = artwork.getPortfolio();
        portfolio.setTotalSalesVolume(portfolio.getTotalSalesVolume().add(artwork.getPrice()));
        artistPortfolioRepository.save(portfolio);

        return mapToDto(transaction);
    }

    @Transactional(readOnly = true)
    public List<TransactionResultDto> getCollectorHistory(Long collectorId) {
        return transactionRepository.findByCollectorIdOrderByPurchaseDateDesc(collectorId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResultDto> getPlatformTransactions() {
        return transactionRepository.findAllByOrderByPurchaseDateDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private TransactionResultDto mapToDto(ArtTransaction transaction) {
        return TransactionResultDto.builder()
                .id(transaction.getId())
                .artworkId(transaction.getArtwork().getId())
                .artworkTitle(transaction.getArtwork().getTitle())
                .artworkMediaUrl(transaction.getArtwork().getMediaUrl())
                .transactionAmount(transaction.getTransactionAmount())
                .status(transaction.getStatus())
                .purchaseDate(transaction.getPurchaseDate())
                .build();
    }
}