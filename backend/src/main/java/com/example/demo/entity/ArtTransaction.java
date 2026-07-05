package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "art_transaction")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArtTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collector_id", nullable = false)
    private PlatformAccount collector;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artwork_id", nullable = false, unique = true)
    private ArtworkListing artwork;

    @Column(nullable = false)
    private BigDecimal transactionAmount;

    @Column(nullable = false)
    @Builder.Default
    private String status = "COMPLETED";

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime purchaseDate;
}