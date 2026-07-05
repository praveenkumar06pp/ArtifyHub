package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.PortfolioStatsDto;
import com.example.demo.dto.PortfolioUpdateDto;
import com.example.demo.service.PortfolioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins = "*")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ARTIST')")
    public PortfolioUpdateDto updatePortfolio(
            @PathVariable Long id,
            @Valid @RequestBody PortfolioUpdateDto dto) {

        return portfolioService.updatePortfolio(id, dto);
    }

    @GetMapping("/{id}/stats")
    public PortfolioStatsDto getPortfolioStats(
            @PathVariable Long id) {

        return portfolioService.getPortfolioStats(id);
    }

}