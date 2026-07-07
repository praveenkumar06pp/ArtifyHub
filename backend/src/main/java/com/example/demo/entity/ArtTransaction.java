package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "art_transaction")
public class ArtTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collector_id", nullable = false)
    private PlatformAccount collector;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artwork_id", unique = true, nullable = false)
    private ArtworkListing artwork;

    @Column(name = "transaction_amount", nullable = false)
    private BigDecimal transactionAmount;

    @Column(nullable = false)
    @Builder.Default
    private String status = "COMPLETED";

    @CreationTimestamp
    @Column(name = "purchase_date", nullable = false, updatable = false)
    private LocalDateTime purchaseDate;
}