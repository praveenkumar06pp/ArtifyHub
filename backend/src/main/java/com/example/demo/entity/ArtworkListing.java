// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import org.hibernate.annotations.CreationTimestamp;

// import java.math.BigDecimal;
// import java.time.LocalDateTime;
// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artwork_listing")
// public class ArtworkListing {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "portfolio_id", nullable = false)
//     private ArtistPortfolio portfolio;

//     @Column(nullable = false)
//     private String title;

//     @Column(columnDefinition = "TEXT")
//     private String description;

//     @Column(nullable = false)
//     private BigDecimal price;

//     @Column(name = "media_url", nullable = false, length = 500)
//     private String mediaUrl;

//     @Column(name = "availability_status", nullable = false)
//     @Builder.Default
//     private String availabilityStatus = "AVAILABLE";

//     @Column(nullable = true)
//     private String category;

//     @Column(length = 500)
//     private String tags;

//     @Column(name = "like_count", nullable = false)
//     @Builder.Default
//     private Integer likeCount = 0;

//     @Column(name = "view_count", nullable = false)
//     @Builder.Default
//     private Integer viewCount = 0;

//     @Column(name = "is_featured", nullable = false)
//     @Builder.Default
//     private Boolean isFeatured = false;

//     @Version
//     private Long version;

//     @CreationTimestamp
//     @Column(name = "created_at", nullable = false, updatable = false)
//     private LocalDateTime createdAt;

//     @OneToOne(mappedBy = "artwork", fetch = FetchType.LAZY)
//     private ArtTransaction transaction;

//     @OneToMany(mappedBy = "artwork", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//     private List<ArtworkLike> likes;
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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(
   name = "artwork_listing"
)
public class ArtworkListing {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @ManyToOne(
      fetch = FetchType.LAZY
   )
   @JoinColumn(
      name = "portfolio_id",
      nullable = false
   )
   private ArtistPortfolio portfolio;
   @Column(
      nullable = false
   )
   private String title;
   @Column(
      columnDefinition = "TEXT"
   )
   private String description;
   @Column(
      nullable = false
   )
   private BigDecimal price;
   @Column(
      name = "media_url",
      nullable = false,
      length = 500
   )
   private String mediaUrl;
   @Column(
      name = "availability_status",
      nullable = false
   )
   private String availabilityStatus;
   @Column(
      nullable = true
   )
   private String category;
   @Column(
      length = 500
   )
   private String tags;
   @Column(
      name = "like_count",
      nullable = false
   )
   private Integer likeCount;
   @Column(
      name = "view_count",
      nullable = false
   )
   private Integer viewCount;
   @Column(
      name = "is_featured",
      nullable = false
   )
   private Boolean isFeatured;
   @Version
   private Long version;
   @CreationTimestamp
   @Column(
      name = "created_at",
      nullable = false,
      updatable = false
   )
   private LocalDateTime createdAt;
   @OneToOne(
      mappedBy = "artwork",
      fetch = FetchType.LAZY
   )
   private ArtTransaction transaction;
   @OneToMany(
      mappedBy = "artwork",
      cascade = {CascadeType.ALL},
      fetch = FetchType.LAZY
   )
   private List<ArtworkLike> likes;

   @Generated
   private static String $default$availabilityStatus() {
      return "AVAILABLE";
   }

   @Generated
   private static Integer $default$likeCount() {
      return 0;
   }

   @Generated
   private static Integer $default$viewCount() {
      return 0;
   }

   @Generated
   private static Boolean $default$isFeatured() {
      return false;
   }

   @Generated
   public static ArtworkListingBuilder builder() {
      return new ArtworkListingBuilder();
   }

   @Generated
   public Long getId() {
      return this.id;
   }

   @Generated
   public ArtistPortfolio getPortfolio() {
      return this.portfolio;
   }

   @Generated
   public String getTitle() {
      return this.title;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public BigDecimal getPrice() {
      return this.price;
   }

   @Generated
   public String getMediaUrl() {
      return this.mediaUrl;
   }

   @Generated
   public String getAvailabilityStatus() {
      return this.availabilityStatus;
   }

   @Generated
   public String getCategory() {
      return this.category;
   }

   @Generated
   public String getTags() {
      return this.tags;
   }

   @Generated
   public Integer getLikeCount() {
      return this.likeCount;
   }

   @Generated
   public Integer getViewCount() {
      return this.viewCount;
   }

   @Generated
   public Boolean getIsFeatured() {
      return this.isFeatured;
   }

   @Generated
   public Long getVersion() {
      return this.version;
   }

   @Generated
   public LocalDateTime getCreatedAt() {
      return this.createdAt;
   }

   @Generated
   public ArtTransaction getTransaction() {
      return this.transaction;
   }

   @Generated
   public List<ArtworkLike> getLikes() {
      return this.likes;
   }

   @Generated
   public void setId(final Long id) {
      this.id = id;
   }

   @Generated
   public void setPortfolio(final ArtistPortfolio portfolio) {
      this.portfolio = portfolio;
   }

   @Generated
   public void setTitle(final String title) {
      this.title = title;
   }

   @Generated
   public void setDescription(final String description) {
      this.description = description;
   }

   @Generated
   public void setPrice(final BigDecimal price) {
      this.price = price;
   }

   @Generated
   public void setMediaUrl(final String mediaUrl) {
      this.mediaUrl = mediaUrl;
   }

   @Generated
   public void setAvailabilityStatus(final String availabilityStatus) {
      this.availabilityStatus = availabilityStatus;
   }

   @Generated
   public void setCategory(final String category) {
      this.category = category;
   }

   @Generated
   public void setTags(final String tags) {
      this.tags = tags;
   }

   @Generated
   public void setLikeCount(final Integer likeCount) {
      this.likeCount = likeCount;
   }

   @Generated
   public void setViewCount(final Integer viewCount) {
      this.viewCount = viewCount;
   }

   @Generated
   public void setIsFeatured(final Boolean isFeatured) {
      this.isFeatured = isFeatured;
   }

   @Generated
   public void setVersion(final Long version) {
      this.version = version;
   }

   @Generated
   public void setCreatedAt(final LocalDateTime createdAt) {
      this.createdAt = createdAt;
   }

   @Generated
   public void setTransaction(final ArtTransaction transaction) {
      this.transaction = transaction;
   }

   @Generated
   public void setLikes(final List<ArtworkLike> likes) {
      this.likes = likes;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ArtworkListing)) {
         return false;
      } else {
         ArtworkListing other = (ArtworkListing)o;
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

            Object this$likeCount = this.getLikeCount();
            Object other$likeCount = other.getLikeCount();
            if (this$likeCount == null) {
               if (other$likeCount != null) {
                  return false;
               }
            } else if (!this$likeCount.equals(other$likeCount)) {
               return false;
            }

            Object this$viewCount = this.getViewCount();
            Object other$viewCount = other.getViewCount();
            if (this$viewCount == null) {
               if (other$viewCount != null) {
                  return false;
               }
            } else if (!this$viewCount.equals(other$viewCount)) {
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

            Object this$version = this.getVersion();
            Object other$version = other.getVersion();
            if (this$version == null) {
               if (other$version != null) {
                  return false;
               }
            } else if (!this$version.equals(other$version)) {
               return false;
            }

            Object this$portfolio = this.getPortfolio();
            Object other$portfolio = other.getPortfolio();
            if (this$portfolio == null) {
               if (other$portfolio != null) {
                  return false;
               }
            } else if (!this$portfolio.equals(other$portfolio)) {
               return false;
            }

            Object this$title = this.getTitle();
            Object other$title = other.getTitle();
            if (this$title == null) {
               if (other$title != null) {
                  return false;
               }
            } else if (!this$title.equals(other$title)) {
               return false;
            }

            Object this$description = this.getDescription();
            Object other$description = other.getDescription();
            if (this$description == null) {
               if (other$description != null) {
                  return false;
               }
            } else if (!this$description.equals(other$description)) {
               return false;
            }

            Object this$price = this.getPrice();
            Object other$price = other.getPrice();
            if (this$price == null) {
               if (other$price != null) {
                  return false;
               }
            } else if (!this$price.equals(other$price)) {
               return false;
            }

            Object this$mediaUrl = this.getMediaUrl();
            Object other$mediaUrl = other.getMediaUrl();
            if (this$mediaUrl == null) {
               if (other$mediaUrl != null) {
                  return false;
               }
            } else if (!this$mediaUrl.equals(other$mediaUrl)) {
               return false;
            }

            Object this$availabilityStatus = this.getAvailabilityStatus();
            Object other$availabilityStatus = other.getAvailabilityStatus();
            if (this$availabilityStatus == null) {
               if (other$availabilityStatus != null) {
                  return false;
               }
            } else if (!this$availabilityStatus.equals(other$availabilityStatus)) {
               return false;
            }

            Object this$category = this.getCategory();
            Object other$category = other.getCategory();
            if (this$category == null) {
               if (other$category != null) {
                  return false;
               }
            } else if (!this$category.equals(other$category)) {
               return false;
            }

            Object this$tags = this.getTags();
            Object other$tags = other.getTags();
            if (this$tags == null) {
               if (other$tags != null) {
                  return false;
               }
            } else if (!this$tags.equals(other$tags)) {
               return false;
            }

            Object this$createdAt = this.getCreatedAt();
            Object other$createdAt = other.getCreatedAt();
            if (this$createdAt == null) {
               if (other$createdAt != null) {
                  return false;
               }
            } else if (!this$createdAt.equals(other$createdAt)) {
               return false;
            }

            Object this$transaction = this.getTransaction();
            Object other$transaction = other.getTransaction();
            if (this$transaction == null) {
               if (other$transaction != null) {
                  return false;
               }
            } else if (!this$transaction.equals(other$transaction)) {
               return false;
            }

            Object this$likes = this.getLikes();
            Object other$likes = other.getLikes();
            if (this$likes == null) {
               if (other$likes != null) {
                  return false;
               }
            } else if (!this$likes.equals(other$likes)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof ArtworkListing;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $likeCount = this.getLikeCount();
      result = result * 59 + ($likeCount == null ? 43 : $likeCount.hashCode());
      Object $viewCount = this.getViewCount();
      result = result * 59 + ($viewCount == null ? 43 : $viewCount.hashCode());
      Object $isFeatured = this.getIsFeatured();
      result = result * 59 + ($isFeatured == null ? 43 : $isFeatured.hashCode());
      Object $version = this.getVersion();
      result = result * 59 + ($version == null ? 43 : $version.hashCode());
      Object $portfolio = this.getPortfolio();
      result = result * 59 + ($portfolio == null ? 43 : $portfolio.hashCode());
      Object $title = this.getTitle();
      result = result * 59 + ($title == null ? 43 : $title.hashCode());
      Object $description = this.getDescription();
      result = result * 59 + ($description == null ? 43 : $description.hashCode());
      Object $price = this.getPrice();
      result = result * 59 + ($price == null ? 43 : $price.hashCode());
      Object $mediaUrl = this.getMediaUrl();
      result = result * 59 + ($mediaUrl == null ? 43 : $mediaUrl.hashCode());
      Object $availabilityStatus = this.getAvailabilityStatus();
      result = result * 59 + ($availabilityStatus == null ? 43 : $availabilityStatus.hashCode());
      Object $category = this.getCategory();
      result = result * 59 + ($category == null ? 43 : $category.hashCode());
      Object $tags = this.getTags();
      result = result * 59 + ($tags == null ? 43 : $tags.hashCode());
      Object $createdAt = this.getCreatedAt();
      result = result * 59 + ($createdAt == null ? 43 : $createdAt.hashCode());
      Object $transaction = this.getTransaction();
      result = result * 59 + ($transaction == null ? 43 : $transaction.hashCode());
      Object $likes = this.getLikes();
      result = result * 59 + ($likes == null ? 43 : $likes.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "ArtworkListing(id=" + var10000 + ", portfolio=" + String.valueOf(this.getPortfolio()) + ", title=" + this.getTitle() + ", description=" + this.getDescription() + ", price=" + String.valueOf(this.getPrice()) + ", mediaUrl=" + this.getMediaUrl() + ", availabilityStatus=" + this.getAvailabilityStatus() + ", category=" + this.getCategory() + ", tags=" + this.getTags() + ", likeCount=" + String.valueOf(this.getLikeCount()) + ", viewCount=" + String.valueOf(this.getViewCount()) + ", isFeatured=" + String.valueOf(this.getIsFeatured()) + ", version=" + String.valueOf(this.getVersion()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", transaction=" + String.valueOf(this.getTransaction()) + ", likes=" + String.valueOf(this.getLikes()) + ")";
   }

   @Generated
   public ArtworkListing() {
      this.availabilityStatus = $default$availabilityStatus();
      this.likeCount = $default$likeCount();
      this.viewCount = $default$viewCount();
      this.isFeatured = $default$isFeatured();
   }

   @Generated
   public ArtworkListing(final Long id, final ArtistPortfolio portfolio, final String title, final String description, final BigDecimal price, final String mediaUrl, final String availabilityStatus, final String category, final String tags, final Integer likeCount, final Integer viewCount, final Boolean isFeatured, final Long version, final LocalDateTime createdAt, final ArtTransaction transaction, final List<ArtworkLike> likes) {
      this.id = id;
      this.portfolio = portfolio;
      this.title = title;
      this.description = description;
      this.price = price;
      this.mediaUrl = mediaUrl;
      this.availabilityStatus = availabilityStatus;
      this.category = category;
      this.tags = tags;
      this.likeCount = likeCount;
      this.viewCount = viewCount;
      this.isFeatured = isFeatured;
      this.version = version;
      this.createdAt = createdAt;
      this.transaction = transaction;
      this.likes = likes;
   }

   @Generated
   public static class ArtworkListingBuilder {
      @Generated
      private Long id;
      @Generated
      private ArtistPortfolio portfolio;
      @Generated
      private String title;
      @Generated
      private String description;
      @Generated
      private BigDecimal price;
      @Generated
      private String mediaUrl;
      @Generated
      private String availabilityStatus$value;
      @Generated
      private boolean availabilityStatus$set;
      @Generated
      private String category;
      @Generated
      private String tags;
      @Generated
      private Integer likeCount$value;
      @Generated
      private boolean likeCount$set;
      @Generated
      private Integer viewCount$value;
      @Generated
      private boolean viewCount$set;
      @Generated
      private Boolean isFeatured$value;
      @Generated
      private boolean isFeatured$set;
      @Generated
      private Long version;
      @Generated
      private LocalDateTime createdAt;
      @Generated
      private ArtTransaction transaction;
      @Generated
      private List<ArtworkLike> likes;

      @Generated
      ArtworkListingBuilder() {
      }

      @Generated
      public ArtworkListingBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtworkListingBuilder portfolio(final ArtistPortfolio portfolio) {
         this.portfolio = portfolio;
         return this;
      }

      @Generated
      public ArtworkListingBuilder title(final String title) {
         this.title = title;
         return this;
      }

      @Generated
      public ArtworkListingBuilder description(final String description) {
         this.description = description;
         return this;
      }

      @Generated
      public ArtworkListingBuilder price(final BigDecimal price) {
         this.price = price;
         return this;
      }

      @Generated
      public ArtworkListingBuilder mediaUrl(final String mediaUrl) {
         this.mediaUrl = mediaUrl;
         return this;
      }

      @Generated
      public ArtworkListingBuilder availabilityStatus(final String availabilityStatus) {
         this.availabilityStatus$value = availabilityStatus;
         this.availabilityStatus$set = true;
         return this;
      }

      @Generated
      public ArtworkListingBuilder category(final String category) {
         this.category = category;
         return this;
      }

      @Generated
      public ArtworkListingBuilder tags(final String tags) {
         this.tags = tags;
         return this;
      }

      @Generated
      public ArtworkListingBuilder likeCount(final Integer likeCount) {
         this.likeCount$value = likeCount;
         this.likeCount$set = true;
         return this;
      }

      @Generated
      public ArtworkListingBuilder viewCount(final Integer viewCount) {
         this.viewCount$value = viewCount;
         this.viewCount$set = true;
         return this;
      }

      @Generated
      public ArtworkListingBuilder isFeatured(final Boolean isFeatured) {
         this.isFeatured$value = isFeatured;
         this.isFeatured$set = true;
         return this;
      }

      @Generated
      public ArtworkListingBuilder version(final Long version) {
         this.version = version;
         return this;
      }

      @Generated
      public ArtworkListingBuilder createdAt(final LocalDateTime createdAt) {
         this.createdAt = createdAt;
         return this;
      }

      @Generated
      public ArtworkListingBuilder transaction(final ArtTransaction transaction) {
         this.transaction = transaction;
         return this;
      }

      @Generated
      public ArtworkListingBuilder likes(final List<ArtworkLike> likes) {
         this.likes = likes;
         return this;
      }

      @Generated
      public ArtworkListing build() {
         String availabilityStatus$value = this.availabilityStatus$value;
         if (!this.availabilityStatus$set) {
            availabilityStatus$value = ArtworkListing.$default$availabilityStatus();
         }

         Integer likeCount$value = this.likeCount$value;
         if (!this.likeCount$set) {
            likeCount$value = ArtworkListing.$default$likeCount();
         }

         Integer viewCount$value = this.viewCount$value;
         if (!this.viewCount$set) {
            viewCount$value = ArtworkListing.$default$viewCount();
         }

         Boolean isFeatured$value = this.isFeatured$value;
         if (!this.isFeatured$set) {
            isFeatured$value = ArtworkListing.$default$isFeatured();
         }

         return new ArtworkListing(this.id, this.portfolio, this.title, this.description, this.price, this.mediaUrl, availabilityStatus$value, this.category, this.tags, likeCount$value, viewCount$value, isFeatured$value, this.version, this.createdAt, this.transaction, this.likes);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "ArtworkListing.ArtworkListingBuilder(id=" + var10000 + ", portfolio=" + String.valueOf(this.portfolio) + ", title=" + this.title + ", description=" + this.description + ", price=" + String.valueOf(this.price) + ", mediaUrl=" + this.mediaUrl + ", availabilityStatus$value=" + this.availabilityStatus$value + ", category=" + this.category + ", tags=" + this.tags + ", likeCount$value=" + String.valueOf(this.likeCount$value) + ", viewCount$value=" + String.valueOf(this.viewCount$value) + ", isFeatured$value=" + String.valueOf(this.isFeatured$value) + ", version=" + String.valueOf(this.version) + ", createdAt=" + String.valueOf(this.createdAt) + ", transaction=" + String.valueOf(this.transaction) + ", likes=" + String.valueOf(this.likes) + ")";
      }
   }
}
