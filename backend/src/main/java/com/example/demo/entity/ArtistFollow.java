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
// @Table(name = "artist_follow", uniqueConstraints = @UniqueConstraint(columnNames = {"follower_id", "artist_portfolio_id"}))
// public class ArtistFollow {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "follower_id", nullable = false)
//     private PlatformAccount follower;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "artist_portfolio_id", nullable = false)
//     private ArtistPortfolio artistPortfolio;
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
   name = "artist_follow",
   uniqueConstraints = {@UniqueConstraint(
   columnNames = {"follower_id", "artist_portfolio_id"}
)}
)
public class ArtistFollow {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "follower_id",
      nullable = false
   )
   private PlatformAccount follower;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "artist_portfolio_id",
      nullable = false
   )
   private ArtistPortfolio artistPortfolio;

   @Generated
   public static ArtistFollowBuilder builder() {
      return new ArtistFollowBuilder();
   }

   @Generated
   public Long getId() {
      return this.id;
   }

   @Generated
   public PlatformAccount getFollower() {
      return this.follower;
   }

   @Generated
   public ArtistPortfolio getArtistPortfolio() {
      return this.artistPortfolio;
   }

   @Generated
   public void setId(final Long id) {
      this.id = id;
   }

   @Generated
   public void setFollower(final PlatformAccount follower) {
      this.follower = follower;
   }

   @Generated
   public void setArtistPortfolio(final ArtistPortfolio artistPortfolio) {
      this.artistPortfolio = artistPortfolio;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ArtistFollow)) {
         return false;
      } else {
         ArtistFollow other = (ArtistFollow)o;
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

            Object this$follower = this.getFollower();
            Object other$follower = other.getFollower();
            if (this$follower == null) {
               if (other$follower != null) {
                  return false;
               }
            } else if (!this$follower.equals(other$follower)) {
               return false;
            }

            Object this$artistPortfolio = this.getArtistPortfolio();
            Object other$artistPortfolio = other.getArtistPortfolio();
            if (this$artistPortfolio == null) {
               if (other$artistPortfolio != null) {
                  return false;
               }
            } else if (!this$artistPortfolio.equals(other$artistPortfolio)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof ArtistFollow;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $follower = this.getFollower();
      result = result * 59 + ($follower == null ? 43 : $follower.hashCode());
      Object $artistPortfolio = this.getArtistPortfolio();
      result = result * 59 + ($artistPortfolio == null ? 43 : $artistPortfolio.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "ArtistFollow(id=" + var10000 + ", follower=" + String.valueOf(this.getFollower()) + ", artistPortfolio=" + String.valueOf(this.getArtistPortfolio()) + ")";
   }

   @Generated
   public ArtistFollow() {
   }

   @Generated
   public ArtistFollow(final Long id, final PlatformAccount follower, final ArtistPortfolio artistPortfolio) {
      this.id = id;
      this.follower = follower;
      this.artistPortfolio = artistPortfolio;
   }

   @Generated
   public static class ArtistFollowBuilder {
      @Generated
      private Long id;
      @Generated
      private PlatformAccount follower;
      @Generated
      private ArtistPortfolio artistPortfolio;

      @Generated
      ArtistFollowBuilder() {
      }

      @Generated
      public ArtistFollowBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtistFollowBuilder follower(final PlatformAccount follower) {
         this.follower = follower;
         return this;
      }

      @Generated
      public ArtistFollowBuilder artistPortfolio(final ArtistPortfolio artistPortfolio) {
         this.artistPortfolio = artistPortfolio;
         return this;
      }

      @Generated
      public ArtistFollow build() {
         return new ArtistFollow(this.id, this.follower, this.artistPortfolio);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "ArtistFollow.ArtistFollowBuilder(id=" + var10000 + ", follower=" + String.valueOf(this.follower) + ", artistPortfolio=" + String.valueOf(this.artistPortfolio) + ")";
      }
   }
}
