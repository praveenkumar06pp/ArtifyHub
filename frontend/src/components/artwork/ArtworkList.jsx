import React, { useEffect, useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import {
  fetchMarketplace,
  setActiveCategory,
  setSort,
  updateItem,
} from "../../store/slices/artworkSlice";
import { showToast } from "../../store/slices/uiSlice";
import * as artworkService from "../../services/artworkService";
import * as transactionService from "../../services/transactionService";
import EmptyState from "../common/EmptyState";
import ArtworkDetailModal from "./ArtworkDetailModal";
import ArtworkForm from "./ArtworkForm";

const CATEGORY_PILLS = [
  "All",
  "Illustration",
  "Anime",
  "UI/UX Design",
  "Concept Art",
  "3D Art",
  "NFT Art",
  "Pixel Art",
];

// Main marketplace listing page with search, category filter, sort, and
// purchase capability.
export default function ArtworkList() {
  const dispatch = useDispatch();
  const { items, loading, activeCategory } = useSelector((state) => state.artwork);
  const { role } = useSelector((state) => state.auth);

  const [searchInput, setSearchInput] = useState("");
  const [selectedArtwork, setSelectedArtwork] = useState(null);
  const [showUploadForm, setShowUploadForm] = useState(false);

  useEffect(() => {
    dispatch(fetchMarketplace({}));
  }, [dispatch]);

  const handleSearchSubmit = (e) => {
    e.preventDefault();
    dispatch(fetchMarketplace({ keyword: searchInput }));
  };

  const handleSort = (sortKey) => {
    dispatch(setSort(sortKey));
    dispatch(fetchMarketplace({ sort: sortKey }));
  };

  const handleCategoryPill = (category) => {
    dispatch(setActiveCategory(category === "All" ? "" : category));
  };

  const handleCardClick = async (artwork) => {
    try {
      const response = await artworkService.recordView(artwork.id);
      dispatch(updateItem(response.data));
      setSelectedArtwork(response.data);
    } catch (err) {
      setSelectedArtwork(artwork);
    }
  };

  const handleLike = async (artwork) => {
    const response = await artworkService.toggleLike(artwork.id);
    dispatch(updateItem(response.data));
    setSelectedArtwork(response.data);
  };

  const handleBuyNow = async (artwork) => {
    try {
      await transactionService.purchaseArtwork(artwork.id);
      dispatch(showToast("Purchase successful!"));
      dispatch(fetchMarketplace({}));
    } catch (err) {
      const message = err.response?.data?.message || "Purchase failed";
      dispatch(showToast(message, "error"));
    }
  };

  const handleUpdateStatus = async (artwork, newStatus) => {
    const response = await artworkService.updateArtworkStatus(artwork.id, newStatus);
    dispatch(updateItem(response.data));
    dispatch(fetchMarketplace({}));
  };

  const filteredItems = activeCategory
    ? items.filter((item) => item.category === activeCategory)
    : items;

  return (
    <div className="artwork-list-page">
      <h1>Marketplace</h1>

      <form onSubmit={handleSearchSubmit} className="search-form">
        <input
          type="text"
          placeholder="Search artworks..."
          value={searchInput}
          onChange={(e) => setSearchInput(e.target.value)}
        />
        <button type="submit">Search</button>
      </form>

      <div className="sort-buttons">
        <button type="button" onClick={() => handleSort("")}>
          Latest
        </button>
        <button type="button" onClick={() => handleSort("liked")}>
          Most Liked
        </button>
      </div>

      <div className="category-pills">
        {CATEGORY_PILLS.map((category) => (
          <button
            key={category}
            type="button"
            className={
              (category === "All" && !activeCategory) || activeCategory === category
                ? "pill active"
                : "pill"
            }
            onClick={() => handleCategoryPill(category)}
          >
            {category}
          </button>
        ))}
      </div>

      {role === "DIGITAL_ARTIST" && (
        <button type="button" onClick={() => setShowUploadForm(true)}>
          + Upload Artwork
        </button>
      )}

      {loading && <div className="spinner" role="status" aria-label="loading" />}

      {!loading && filteredItems.length === 0 && <EmptyState message="No artworks found" />}

      {!loading && filteredItems.length > 0 && (
        <div className="artwork-grid">
          {filteredItems.map((artwork) => (
            <div key={artwork.id} className="artwork-card" onClick={() => handleCardClick(artwork)}>
              <img src={artwork.mediaUrl} alt={artwork.title} />
              <h3>{artwork.title}</h3>
              <p>by {artwork.artistName}</p>
              <p>{artwork.likeCount} likes</p>
              <p>{artwork.viewCount} views</p>
              <p className="price">${artwork.price}</p>
              <span className="badge category-badge">{artwork.category}</span>
              <span className={`badge status-badge status-${artwork.availabilityStatus?.toLowerCase()}`}>
                {artwork.availabilityStatus}
              </span>

              {role === "ART_COLLECTOR" && artwork.availabilityStatus === "AVAILABLE" && (
                <button
                  type="button"
                  onClick={(e) => {
                    e.stopPropagation();
                    handleBuyNow(artwork);
                  }}
                >
                  Buy Now
                </button>
              )}

              {role === "DIGITAL_ARTIST" && (
                <button
                  type="button"
                  onClick={(e) => {
                    e.stopPropagation();
                    handleUpdateStatus(
                      artwork,
                      artwork.availabilityStatus === "HIDDEN" ? "AVAILABLE" : "HIDDEN"
                    );
                  }}
                >
                  {artwork.availabilityStatus === "HIDDEN" ? "Unhide" : "Hide"}
                </button>
              )}
            </div>
          ))}
        </div>
      )}

      {selectedArtwork && (
        <ArtworkDetailModal
          artwork={selectedArtwork}
          onLike={() => handleLike(selectedArtwork)}
          onBuy={() => handleBuyNow(selectedArtwork)}
          onClose={() => setSelectedArtwork(null)}
        />
      )}

      {showUploadForm && <ArtworkForm onClose={() => setShowUploadForm(false)} />}
    </div>
  );
}
