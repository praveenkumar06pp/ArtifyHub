package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.TransactionResultDto;
import com.example.demo.service.TransactionOrchestrationService;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionOrchestrationService transactionService;

    @PostMapping("/purchase/{artworkId}")
    public TransactionResultDto purchaseArtwork(
            @PathVariable Long artworkId) {

        return transactionService.purchaseArtwork(artworkId);
    }

    @GetMapping("/collector/{collectorId}")
    public List<TransactionResultDto> getCollectorHistory(
            @PathVariable Long collectorId) {

        return transactionService.getCollectorHistory(collectorId);
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public List<TransactionResultDto> getPlatformTransactions() {

        return transactionService.getPlatformTransactions();
    }

}