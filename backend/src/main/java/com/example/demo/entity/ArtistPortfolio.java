// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// import java.math.BigDecimal;
// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artist_portfolio")
// public class ArtistPortfolio {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @OneToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "account_id", nullable = false)
//     private PlatformAccount account;

//     @Column(name = "biography", columnDefinition = "TEXT")
//     private String biography;

//     @Column(length = 500)
//     private String skills;

//     @Column(name = "portfolio_url", nullable = true)
//     private String portfolioUrl;

//     @Column(name = "instagram_url", nullable = true)
//     private String instagramUrl;

//     @Column(name = "twitter_url", nullable = true)
//     private String twitterUrl;

//     @Column(name = "total_sales_volume", nullable = false)
//     @Builder.Default
//     private BigDecimal totalSalesVolume = BigDecimal.ZERO;

//     @Column(name = "follower_count", nullable = false)
//     @Builder.Default
//     private Integer followerCount = 0;

//     @Column(name = "is_featured", nullable = false)
//     @Builder.Default
//     private Boolean isFeatured = false;

//     @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtworkListing> artworks;

//     @OneToMany(mappedBy = "artistPortfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtistFollow> followers;
// }

// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.demo.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.List;
import lombok.Generated;

@Entity
@Table(
   name = "artist_portfolio"
)
public class ArtistPortfolio {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @OneToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "account_id",
      nullable = false
   )
   private PlatformAccount account;
   @Column(
      name = "biography",
      columnDefinition = "TEXT"
   )
   private String biography;
   @Column(
      length = 500
   )
   private String skills;
   @Column(
      name = "portfolio_url",
      nullable = true
   )
   private String portfolioUrl;
   @Column(
      name = "instagram_url",
      nullable = true
   )
   private String instagramUrl;
   @Column(
      name = "twitter_url",
      nullable = true
   )
   private String twitterUrl;
   @Column(
      name = "total_sales_volume",
      nullable = false
   )
   private BigDecimal totalSalesVolume;
   @Column(
      name = "follower_count",
      nullable = false
   )
   private Integer followerCount;
   @Column(
      name = "is_featured",
      nullable = false
   )
   private Boolean isFeatured;
   @OneToMany(
      mappedBy = "portfolio",
      cascade = {CascadeType.ALL},
      fetch = FetchType.LAZY
   )
   private List<ArtworkListing> artworks;
   @OneToMany(
      mappedBy = "artistPortfolio",
      cascade = {CascadeType.ALL},
      fetch = FetchType.LAZY
   )
   private List<ArtistFollow> followers;

   @Generated
   private static BigDecimal $default$totalSalesVolume() {
      return BigDecimal.ZERO;
   }

   @Generated
   private static Integer $default$followerCount() {
      return 0;
   }

   @Generated
   private static Boolean $default$isFeatured() {
      return false;
   }

   @Generated
   public static ArtistPortfolioBuilder builder() {
      return new ArtistPortfolioBuilder();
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
   public String getBiography() {
      return this.biography;
   }

   @Generated
   public String getSkills() {
      return this.skills;
   }

   @Generated
   public String getPortfolioUrl() {
      return this.portfolioUrl;
   }

   @Generated
   public String getInstagramUrl() {
      return this.instagramUrl;
   }

   @Generated
   public String getTwitterUrl() {
      return this.twitterUrl;
   }

   @Generated
   public BigDecimal getTotalSalesVolume() {
      return this.totalSalesVolume;
   }

   @Generated
   public Integer getFollowerCount() {
      return this.followerCount;
   }

   @Generated
   public Boolean getIsFeatured() {
      return this.isFeatured;
   }

   @Generated
   public List<ArtworkListing> getArtworks() {
      return this.artworks;
   }

   @Generated
   public List<ArtistFollow> getFollowers() {
      return this.followers;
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
   public void setBiography(final String biography) {
      this.biography = biography;
   }

   @Generated
   public void setSkills(final String skills) {
      this.skills = skills;
   }

   @Generated
   public void setPortfolioUrl(final String portfolioUrl) {
      this.portfolioUrl = portfolioUrl;
   }

   @Generated
   public void setInstagramUrl(final String instagramUrl) {
      this.instagramUrl = instagramUrl;
   }

   @Generated
   public void setTwitterUrl(final String twitterUrl) {
      this.twitterUrl = twitterUrl;
   }

   @Generated
   public void setTotalSalesVolume(final BigDecimal totalSalesVolume) {
      this.totalSalesVolume = totalSalesVolume;
   }

   @Generated
   public void setFollowerCount(final Integer followerCount) {
      this.followerCount = followerCount;
   }

   @Generated
   public void setIsFeatured(final Boolean isFeatured) {
      this.isFeatured = isFeatured;
   }

   @Generated
   public void setArtworks(final List<ArtworkListing> artworks) {
      this.artworks = artworks;
   }

   @Generated
   public void setFollowers(final List<ArtistFollow> followers) {
      this.followers = followers;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ArtistPortfolio)) {
         return false;
      } else {
         ArtistPortfolio other = (ArtistPortfolio)o;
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

            Object this$followerCount = this.getFollowerCount();
            Object other$followerCount = other.getFollowerCount();
            if (this$followerCount == null) {
               if (other$followerCount != null) {
                  return false;
               }
            } else if (!this$followerCount.equals(other$followerCount)) {
               return false;
            }

            Object this$isFeatured = this.getIsFeatured();
            Object other$isFeatured = other.getIsFeatured();
            if (this$isFeatured == null) {
               if (other$isFeatured != null) {
                  return false;
               }
            } else if (!this$isFeatured.equals(other$isFeatured)) {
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

            Object this$biography = this.getBiography();
            Object other$biography = other.getBiography();
            if (this$biography == null) {
               if (other$biography != null) {
                  return false;
               }
            } else if (!this$biography.equals(other$biography)) {
               return false;
            }

            Object this$skills = this.getSkills();
            Object other$skills = other.getSkills();
            if (this$skills == null) {
               if (other$skills != null) {
                  return false;
               }
            } else if (!this$skills.equals(other$skills)) {
               return false;
            }

            Object this$portfolioUrl = this.getPortfolioUrl();
            Object other$portfolioUrl = other.getPortfolioUrl();
            if (this$portfolioUrl == null) {
               if (other$portfolioUrl != null) {
                  return false;
               }
            } else if (!this$portfolioUrl.equals(other$portfolioUrl)) {
               return false;
            }

            Object this$instagramUrl = this.getInstagramUrl();
            Object other$instagramUrl = other.getInstagramUrl();
            if (this$instagramUrl == null) {
               if (other$instagramUrl != null) {
                  return false;
               }
            } else if (!this$instagramUrl.equals(other$instagramUrl)) {
               return false;
            }

            Object this$twitterUrl = this.getTwitterUrl();
            Object other$twitterUrl = other.getTwitterUrl();
            if (this$twitterUrl == null) {
               if (other$twitterUrl != null) {
                  return false;
               }
            } else if (!this$twitterUrl.equals(other$twitterUrl)) {
               return false;
            }

            Object this$totalSalesVolume = this.getTotalSalesVolume();
            Object other$totalSalesVolume = other.getTotalSalesVolume();
            if (this$totalSalesVolume == null) {
               if (other$totalSalesVolume != null) {
                  return false;
               }
            } else if (!this$totalSalesVolume.equals(other$totalSalesVolume)) {
               return false;
            }

            Object this$artworks = this.getArtworks();
            Object other$artworks = other.getArtworks();
            if (this$artworks == null) {
               if (other$artworks != null) {
                  return false;
               }
            } else if (!this$artworks.equals(other$artworks)) {
               return false;
            }

            Object this$followers = this.getFollowers();
            Object other$followers = other.getFollowers();
            if (this$followers == null) {
               if (other$followers != null) {
                  return false;
               }
            } else if (!this$followers.equals(other$followers)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof ArtistPortfolio;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $followerCount = this.getFollowerCount();
      result = result * 59 + ($followerCount == null ? 43 : $followerCount.hashCode());
      Object $isFeatured = this.getIsFeatured();
      result = result * 59 + ($isFeatured == null ? 43 : $isFeatured.hashCode());
      Object $account = this.getAccount();
      result = result * 59 + ($account == null ? 43 : $account.hashCode());
      Object $biography = this.getBiography();
      result = result * 59 + ($biography == null ? 43 : $biography.hashCode());
      Object $skills = this.getSkills();
      result = result * 59 + ($skills == null ? 43 : $skills.hashCode());
      Object $portfolioUrl = this.getPortfolioUrl();
      result = result * 59 + ($portfolioUrl == null ? 43 : $portfolioUrl.hashCode());
      Object $instagramUrl = this.getInstagramUrl();
      result = result * 59 + ($instagramUrl == null ? 43 : $instagramUrl.hashCode());
      Object $twitterUrl = this.getTwitterUrl();
      result = result * 59 + ($twitterUrl == null ? 43 : $twitterUrl.hashCode());
      Object $totalSalesVolume = this.getTotalSalesVolume();
      result = result * 59 + ($totalSalesVolume == null ? 43 : $totalSalesVolume.hashCode());
      Object $artworks = this.getArtworks();
      result = result * 59 + ($artworks == null ? 43 : $artworks.hashCode());
      Object $followers = this.getFollowers();
      result = result * 59 + ($followers == null ? 43 : $followers.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "ArtistPortfolio(id=" + var10000 + ", account=" + String.valueOf(this.getAccount()) + ", biography=" + this.getBiography() + ", skills=" + this.getSkills() + ", portfolioUrl=" + this.getPortfolioUrl() + ", instagramUrl=" + this.getInstagramUrl() + ", twitterUrl=" + this.getTwitterUrl() + ", totalSalesVolume=" + String.valueOf(this.getTotalSalesVolume()) + ", followerCount=" + String.valueOf(this.getFollowerCount()) + ", isFeatured=" + String.valueOf(this.getIsFeatured()) + ", artworks=" + String.valueOf(this.getArtworks()) + ", followers=" + String.valueOf(this.getFollowers()) + ")";
   }

   @Generated
   public ArtistPortfolio() {
      this.totalSalesVolume = $default$totalSalesVolume();
      this.followerCount = $default$followerCount();
      this.isFeatured = $default$isFeatured();
   }

   @Generated
   public ArtistPortfolio(final Long id, final PlatformAccount account, final String biography, final String skills, final String portfolioUrl, final String instagramUrl, final String twitterUrl, final BigDecimal totalSalesVolume, final Integer followerCount, final Boolean isFeatured, final List<ArtworkListing> artworks, final List<ArtistFollow> followers) {
      this.id = id;
      this.account = account;
      this.biography = biography;
      this.skills = skills;
      this.portfolioUrl = portfolioUrl;
      this.instagramUrl = instagramUrl;
      this.twitterUrl = twitterUrl;
      this.totalSalesVolume = totalSalesVolume;
      this.followerCount = followerCount;
      this.isFeatured = isFeatured;
      this.artworks = artworks;
      this.followers = followers;
   }

   @Generated
   public static class ArtistPortfolioBuilder {
      @Generated
      private Long id;
      @Generated
      private PlatformAccount account;
      @Generated
      private String biography;
      @Generated
      private String skills;
      @Generated
      private String portfolioUrl;
      @Generated
      private String instagramUrl;
      @Generated
      private String twitterUrl;
      @Generated
      private BigDecimal totalSalesVolume$value;
      @Generated
      private boolean totalSalesVolume$set;
      @Generated
      private Integer followerCount$value;
      @Generated
      private boolean followerCount$set;
      @Generated
      private Boolean isFeatured$value;
      @Generated
      private boolean isFeatured$set;
      @Generated
      private List<ArtworkListing> artworks;
      @Generated
      private List<ArtistFollow> followers;

      @Generated
      ArtistPortfolioBuilder() {
      }

      @Generated
      public ArtistPortfolioBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder account(final PlatformAccount account) {
         this.account = account;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder biography(final String biography) {
         this.biography = biography;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder skills(final String skills) {
         this.skills = skills;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder portfolioUrl(final String portfolioUrl) {
         this.portfolioUrl = portfolioUrl;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder instagramUrl(final String instagramUrl) {
         this.instagramUrl = instagramUrl;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder twitterUrl(final String twitterUrl) {
         this.twitterUrl = twitterUrl;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder totalSalesVolume(final BigDecimal totalSalesVolume) {
         this.totalSalesVolume$value = totalSalesVolume;
         this.totalSalesVolume$set = true;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder followerCount(final Integer followerCount) {
         this.followerCount$value = followerCount;
         this.followerCount$set = true;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder isFeatured(final Boolean isFeatured) {
         this.isFeatured$value = isFeatured;
         this.isFeatured$set = true;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder artworks(final List<ArtworkListing> artworks) {
         this.artworks = artworks;
         return this;
      }

      @Generated
      public ArtistPortfolioBuilder followers(final List<ArtistFollow> followers) {
         this.followers = followers;
         return this;
      }

      @Generated
      public ArtistPortfolio build() {
         BigDecimal totalSalesVolume$value = this.totalSalesVolume$value;
         if (!this.totalSalesVolume$set) {
            totalSalesVolume$value = ArtistPortfolio.$default$totalSalesVolume();
         }

         Integer followerCount$value = this.followerCount$value;
         if (!this.followerCount$set) {
            followerCount$value = ArtistPortfolio.$default$followerCount();
         }

         Boolean isFeatured$value = this.isFeatured$value;
         if (!this.isFeatured$set) {
            isFeatured$value = ArtistPortfolio.$default$isFeatured();
         }

         return new ArtistPortfolio(this.id, this.account, this.biography, this.skills, this.portfolioUrl, this.instagramUrl, this.twitterUrl, totalSalesVolume$value, followerCount$value, isFeatured$value, this.artworks, this.followers);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "ArtistPortfolio.ArtistPortfolioBuilder(id=" + var10000 + ", account=" + String.valueOf(this.account) + ", biography=" + this.biography + ", skills=" + this.skills + ", portfolioUrl=" + this.portfolioUrl + ", instagramUrl=" + this.instagramUrl + ", twitterUrl=" + this.twitterUrl + ", totalSalesVolume$value=" + String.valueOf(this.totalSalesVolume$value) + ", followerCount$value=" + String.valueOf(this.followerCount$value) + ", isFeatured$value=" + String.valueOf(this.isFeatured$value) + ", artworks=" + String.valueOf(this.artworks) + ", followers=" + String.valueOf(this.followers) + ")";
      }
   }
}
