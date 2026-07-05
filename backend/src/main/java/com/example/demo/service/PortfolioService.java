package com.example.demo.service;

import com.example.demo.dto.PortfolioStatsDto;
import com.example.demo.dto.PortfolioUpdateDto;

public interface PortfolioService {

    PortfolioUpdateDto updatePortfolio(Long id,
                                       PortfolioUpdateDto dto);

    PortfolioStatsDto getPortfolioStats(Long id);

}