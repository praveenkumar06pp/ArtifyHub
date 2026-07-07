// package com.example.demo.entity;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import org.hibernate.annotations.CreationTimestamp;

// import java.time.LocalDateTime;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @Entity
// @Table(name = "artwork_comment")
// public class Artworkcomment {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "account_id", nullable = false)
//     private PlatformAccount account;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "artwork_id", nullable = false)
//     private ArtworkListing artwork;

//     @Column(columnDefinition = "TEXT", nullable = false)
//     private String content;

//     @CreationTimestamp
//     @Column(name = "created_at", nullable = false, updatable = false)
//     private LocalDateTime createdAt;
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
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(
   name = "artwork_comment"
)
public class Artworkcomment {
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
   @Column(
      columnDefinition = "TEXT",
      nullable = false
   )
   private String content;
   @CreationTimestamp
   @Column(
      name = "created_at",
      nullable = false,
      updatable = false
   )
   private LocalDateTime createdAt;

   @Generated
   public static ArtworkcommentBuilder builder() {
      return new ArtworkcommentBuilder();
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
   public String getContent() {
      return this.content;
   }

   @Generated
   public LocalDateTime getCreatedAt() {
      return this.createdAt;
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
   public void setContent(final String content) {
      this.content = content;
   }

   @Generated
   public void setCreatedAt(final LocalDateTime createdAt) {
      this.createdAt = createdAt;
   }

   @Generated
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Artworkcomment)) {
         return false;
      } else {
         Artworkcomment other = (Artworkcomment)o;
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

            Object this$content = this.getContent();
            Object other$content = other.getContent();
            if (this$content == null) {
               if (other$content != null) {
                  return false;
               }
            } else if (!this$content.equals(other$content)) {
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(final Object other) {
      return other instanceof Artworkcomment;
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
      Object $content = this.getContent();
      result = result * 59 + ($content == null ? 43 : $content.hashCode());
      Object $createdAt = this.getCreatedAt();
      result = result * 59 + ($createdAt == null ? 43 : $createdAt.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getId());
      return "Artworkcomment(id=" + var10000 + ", account=" + String.valueOf(this.getAccount()) + ", artwork=" + String.valueOf(this.getArtwork()) + ", content=" + this.getContent() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
   }

   @Generated
   public Artworkcomment() {
   }

   @Generated
   public Artworkcomment(final Long id, final PlatformAccount account, final ArtworkListing artwork, final String content, final LocalDateTime createdAt) {
      this.id = id;
      this.account = account;
      this.artwork = artwork;
      this.content = content;
      this.createdAt = createdAt;
   }

   @Generated
   public static class ArtworkcommentBuilder {
      @Generated
      private Long id;
      @Generated
      private PlatformAccount account;
      @Generated
      private ArtworkListing artwork;
      @Generated
      private String content;
      @Generated
      private LocalDateTime createdAt;

      @Generated
      ArtworkcommentBuilder() {
      }

      @Generated
      public ArtworkcommentBuilder id(final Long id) {
         this.id = id;
         return this;
      }

      @Generated
      public ArtworkcommentBuilder account(final PlatformAccount account) {
         this.account = account;
         return this;
      }

      @Generated
      public ArtworkcommentBuilder artwork(final ArtworkListing artwork) {
         this.artwork = artwork;
         return this;
      }

      @Generated
      public ArtworkcommentBuilder content(final String content) {
         this.content = content;
         return this;
      }

      @Generated
      public ArtworkcommentBuilder createdAt(final LocalDateTime createdAt) {
         this.createdAt = createdAt;
         return this;
      }

      @Generated
      public Artworkcomment build() {
         return new Artworkcomment(this.id, this.account, this.artwork, this.content, this.createdAt);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.id);
         return "Artworkcomment.ArtworkcommentBuilder(id=" + var10000 + ", account=" + String.valueOf(this.account) + ", artwork=" + String.valueOf(this.artwork) + ", content=" + this.content + ", createdAt=" + String.valueOf(this.createdAt) + ")";
      }
   }
}
