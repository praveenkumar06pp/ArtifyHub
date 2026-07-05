package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.TransactionResultDto;

public interface TransactionOrchestrationService {

    TransactionResultDto purchaseArtwork(Long artworkId);

    List<TransactionResultDto> getCollectorHistory(Long collectorId);

    List<TransactionResultDto> getPlatformTransactions();

}