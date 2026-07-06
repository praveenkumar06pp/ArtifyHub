package com.example.demo.service;

import com.example.demo.dto.AuthRequestDto;
import com.example.demo.dto.AuthResponseDto;
import com.example.demo.dto.RegisterRequestDto;
import com.example.demo.entity.ArtistPortfolio;
import com.example.demo.entity.PlatformAccount;
import com.example.demo.exception.BusinessValidationException;
import com.example.demo.repository.ArtistPortfolioRepository;
import com.example.demo.repository.PlatformAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PlatformAccountRepository platformAccountRepository;
    private final ArtistPortfolioRepository artistPortfolioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponseDto register(RegisterRequestDto request) {
        platformAccountRepository.findByEmail(request.getEmail()).ifPresent(a -> {
            throw new BusinessValidationException("Email already exists");
        });

        String username = request.getUsername() != null
                ? request.getUsername()
                : request.getEmail().substring(0, request.getEmail().indexOf("@"));

        PlatformAccount account = PlatformAccount.builder()
                .email(request.getEmail())
                .username(username)
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .isActive(true)
                .build();

        account = platformAccountRepository.save(account);

        if ("DIGITAL_ARTIST".equals(request.getRole())) {
            ArtistPortfolio portfolio = ArtistPortfolio.builder()
                    .account(account)
                    .biography(request.getArtistBio())
                    .skills(request.getSkills())
                    .totalSalesVolume(BigDecimal.ZERO)
                    .followerCount(0)
                    .build();

            artistPortfolioRepository.save(portfolio);
        }

        return buildAuthResponse(account);
    }

    @Transactional
    public AuthResponseDto login(AuthRequestDto request) {
        PlatformAccount account = platformAccountRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessValidationException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), account.getPasswordHash())) {
            throw new BusinessValidationException("Invalid email or password");
        }

        return buildAuthResponse(account);
    }

    private AuthResponseDto buildAuthResponse(PlatformAccount account) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("role", account.getRole());
        extraClaims.put("accountId", account.getId());

        String token = jwtService.generateToken(extraClaims, account.getEmail());

        return AuthResponseDto.builder()
                .token(token)
                .role(account.getRole())
                .accountId(account.getId())
                .email(account.getEmail())
                .username(account.getUsername())
                .avatarUrl(account.getAvatarUrl())
                .build();
    }
}