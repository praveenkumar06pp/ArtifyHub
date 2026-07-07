// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import org.hibernate.annotations.CreationTimestamp;

// import java.math.BigDecimal;
// import java.time.LocalDateTime;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "art_transaction")
// public class ArtTransaction {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "collector_id", nullable = false)
//     private PlatformAccount collector;

//     @OneToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "artwork_id", unique = true, nullable = false)
//     private ArtworkListing artwork;

//     @Column(name = "transaction_amount", nullable = false)
//     private BigDecimal transactionAmount;

//     @Column(nullable = false)
//     @Builder.Default
//     private String status = "COMPLETED";

//     @CreationTimestamp
//     @Column(name = "purchase_date", nullable = false, updatable = false)
//     private LocalDateTime purchaseDate;
// }
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(
   name = "art_transaction"
)
public class ArtTransaction {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "collector_id",
      nullable = false
   )
   private PlatformAccount collector;
   @OneToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "artwork_id",
      unique = true,
      nullable = false
   )
   private ArtworkListing artwork;
   @Column(
      name = "transaction_amount",
      nullable = false
   )
   private BigDecimal transactionAmount;
   @Column(
      nullable = false
   )
   private String status;
   @CreationTimestamp
   @Column(
      name = "purchase_date",
      nullable = false,
      updatable = false
   )
   private LocalDateTime purchaseDate;

   @Generated
   private static String $default$status() {
      return "COMPLETED";
   }

   @Generated
   public static ArtTransactionBuilder builder() {
      return new ArtTransactionBuilder();
   }

   @Generated
   public Long getId() {
      return this.id;
   }

   @Generated
   public PlatformAccount getCollector() {
      return this.collector;
   }

   @Generated
   public ArtworkListing getArtwork() {
      return this.artwork;
   }

   @Generated
   public BigDecimal getTransactionAmount() {
      return this.transactionAmount;
   }

   @Generated
   public String getStatus() {
      return this.status;
   }

   @Generated
   public LocalDateTime getPurchaseDate() {
      return this.purchaseDate;
   }

   @Generated
   public void setId(final Long id) {
      this.id = id;
   }

   @Generated
   public void setCollector(final PlatformAccount collector) {
      this.collector = collector;
   }

   @Generated
   public void setArtwork(final ArtworkListing artwork) {
      this.artwork = artwork;
   }

   @Generated
   public void setTransactionAmount(final BigDecimal transactionAmount) {
      this.transactionAmount = transactionAmount;
   }

   @Generated
   public void setStatus(final String status) {
      this.status = status;
   }

   @Generated
   public void setPurchaseDate(final LocalDateTime purchaseDate) {
      this.purchaseDate = purchaseDate;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ArtTransaction)) {
         return false;
      } else {
         ArtTransaction other = (ArtTransaction)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$collector = this.getCollector();
            Object other$collector = other.getCollector();
            if (this$collector == null) {
               if (other$collector != null) {
                  return false;
               }
            } else if (!this$collector.equals(other$collector)) {
               return false;
            }

            Object this$artwork = this.getArtwork();
            Object other$artwork = other.getArtwork();
            if (this$artwork == null) {
               if (other$artwork != null) {
                  return false;
               }
            } else if (!this$artwork.equals(other$artwork)) {
               return false;
            }

            Object this$transactionAmount = this.getTransactionAmount();
            Object other$transactionAmount = other.getTransactionAmount();
            if (this$transactionAmount == null) {
               if (other$transactionAmount != null) {
                  return false;
               }
            } else if (!this$transactionAmount.equals(other$transactionAmount)) {
               return false;
            }

            Object this$status = this.getStatus();
            Object other$status = other.getStatus();
            if (this$status == null) {
               if (other$status != null) {
                  return false;
               }
            } else if (!this$status.equals(other$status)) {
               return false;
            }

            Object this$purchaseDate = this.getPurchaseDate();
            Object other$purchaseDate = other.getPurchaseDate();
            if (this$purchaseDate == null) {
               if (other$purchaseDate != null) {
                  return false;
               }
            } else if (!this$purchaseDate.equals(other$purchaseDate)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof ArtTransaction;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $collector = this.getCollector();
      result = result * 59 + ($collector == null ? 43 : $collector.hashCode());
      Object $artwork = this.getArtwork();
      result = result * 59 + ($artwork == null ? 43 : $artwork.hashCode());
      Object $transactionAmount = this.getTransactionAmount();
      result = result * 59 + ($transactionAmount == null ? 43 : $transactionAmount.hashCode());
      Object $status = this.getStatus();
      result = result * 59 + ($status == null ? 43 : $status.hashCode());
      Object $purchaseDate = this.getPurchaseDate();
      result = result * 59 + ($purchaseDate == null ? 43 : $purchaseDate.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "ArtTransaction(id=" + var10000 + ", collector=" + String.valueOf(this.getCollector()) + ", artwork=" + String.valueOf(this.getArtwork()) + ", transactionAmount=" + String.valueOf(this.getTransactionAmount()) + ", status=" + this.getStatus() + ", purchaseDate=" + String.valueOf(this.getPurchaseDate()) + ")";
   }

   @Generated
   public ArtTransaction() {
      this.status = $default$status();
   }

   @Generated
   public ArtTransaction(final Long id, final PlatformAccount collector, final ArtworkListing artwork, final BigDecimal transactionAmount, final String status, final LocalDateTime purchaseDate) {
      this.id = id;
      this.collector = collector;
      this.artwork = artwork;
      this.transactionAmount = transactionAmount;
      this.status = status;
      this.purchaseDate = purchaseDate;
   }

   @Generated
   public static class ArtTransactionBuilder {
      @Generated
      private Long id;
      @Generated
      private PlatformAccount collector;
      @Generated
      private ArtworkListing artwork;
      @Generated
      private BigDecimal transactionAmount;
      @Generated
      private String status$value;
      @Generated
      private boolean status$set;
      @Generated
      private LocalDateTime purchaseDate;

      @Generated
      ArtTransactionBuilder() {
      }

      @Generated
      public ArtTransactionBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtTransactionBuilder collector(final PlatformAccount collector) {
         this.collector = collector;
         return this;
      }

      @Generated
      public ArtTransactionBuilder artwork(final ArtworkListing artwork) {
         this.artwork = artwork;
         return this;
      }

      @Generated
      public ArtTransactionBuilder transactionAmount(final BigDecimal transactionAmount) {
         this.transactionAmount = transactionAmount;
         return this;
      }

      @Generated
      public ArtTransactionBuilder status(final String status) {
         this.status$value = status;
         this.status$set = true;
         return this;
      }

      @Generated
      public ArtTransactionBuilder purchaseDate(final LocalDateTime purchaseDate) {
         this.purchaseDate = purchaseDate;
         return this;
      }

      @Generated
      public ArtTransaction build() {
         String status$value = this.status$value;
         if (!this.status$set) {
            status$value = ArtTransaction.$default$status();
         }

         return new ArtTransaction(this.id, this.collector, this.artwork, this.transactionAmount, status$value, this.purchaseDate);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "ArtTransaction.ArtTransactionBuilder(id=" + var10000 + ", collector=" + String.valueOf(this.collector) + ", artwork=" + String.valueOf(this.artwork) + ", transactionAmount=" + String.valueOf(this.transactionAmount) + ", status$value=" + this.status$value + ", purchaseDate=" + String.valueOf(this.purchaseDate) + ")";
      }
   }
}
