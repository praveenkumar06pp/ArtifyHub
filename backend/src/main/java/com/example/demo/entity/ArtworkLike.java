// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artwork_like", uniqueConstraints = @UniqueConstraint(columnNames = {"account_id", "artwork_id"}))
// public class ArtworkLike {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "account_id", nullable = false)
//     private PlatformAccount account;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "artwork_id", nullable = false)
//     private ArtworkListing artwork;
// }
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Generated;

@Entity
@Table(
   name = "artwork_like",
   uniqueConstraints = {@UniqueConstraint(
   columnNames = {"account_id", "artwork_id"}
)}
)
public class ArtworkLike {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "account_id",
      nullable = false
   )
   private PlatformAccount account;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "artwork_id",
      nullable = false
   )
   private ArtworkListing artwork;

   @Generated
   public static ArtworkLikeBuilder builder() {
      return new ArtworkLikeBuilder();
   }

   @Generated
   public Long getId() {
      return this.id;
   }

   @Generated
   public PlatformAccount getAccount() {
      return this.account;
   }

   @Generated
   public ArtworkListing getArtwork() {
      return this.artwork;
   }

   @Generated
   public void setId(final Long id) {
      this.id = id;
   }

   @Generated
   public void setAccount(final PlatformAccount account) {
      this.account = account;
   }

   @Generated
   public void setArtwork(final ArtworkListing artwork) {
      this.artwork = artwork;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ArtworkLike)) {
         return false;
      } else {
         ArtworkLike other = (ArtworkLike)o;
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

            Object this$account = this.getAccount();
            Object other$account = other.getAccount();
            if (this$account == null) {
               if (other$account != null) {
                  return false;
               }
            } else if (!this$account.equals(other$account)) {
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof ArtworkLike;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $account = this.getAccount();
      result = result * 59 + ($account == null ? 43 : $account.hashCode());
      Object $artwork = this.getArtwork();
      result = result * 59 + ($artwork == null ? 43 : $artwork.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "ArtworkLike(id=" + var10000 + ", account=" + String.valueOf(this.getAccount()) + ", artwork=" + String.valueOf(this.getArtwork()) + ")";
   }

   @Generated
   public ArtworkLike() {
   }

   @Generated
   public ArtworkLike(final Long id, final PlatformAccount account, final ArtworkListing artwork) {
      this.id = id;
      this.account = account;
      this.artwork = artwork;
   }

   @Generated
   public static class ArtworkLikeBuilder {
      @Generated
      private Long id;
      @Generated
      private PlatformAccount account;
      @Generated
      private ArtworkListing artwork;

      @Generated
      ArtworkLikeBuilder() {
      }

      @Generated
      public ArtworkLikeBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtworkLikeBuilder account(final PlatformAccount account) {
         this.account = account;
         return this;
      }

      @Generated
      public ArtworkLikeBuilder artwork(final ArtworkListing artwork) {
         this.artwork = artwork;
         return this;
      }

      @Generated
      public ArtworkLike build() {
         return new ArtworkLike(this.id, this.account, this.artwork);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "ArtworkLike.ArtworkLikeBuilder(id=" + var10000 + ", account=" + String.valueOf(this.account) + ", artwork=" + String.valueOf(this.artwork) + ")";
      }
   }
}
