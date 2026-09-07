import React, { useEffect, useState, useCallback } from "react";
import { useDispatch, useSelector } from "react-redux";
import * as transactionService from "../../services/transactionService";
import { showToast } from "../../store/slices/uiSlice";
import EmptyState from "../common/EmptyState";

// Wishlist view for the authenticated user.
export default function WishlistPage() {
  const dispatch = useDispatch();
  const accountId = useSelector((state) => state.auth.accountId);

  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(false);

  const loadWishlist = useCallback(async () => {
    if (!accountId) return;
    setLoading(true);
    try {
      const response = await transactionService.getWishlist();
      setItems(response?.data ?? []);
    } catch (err) {
      setItems([]);
      dispatch(showToast("Failed to load wishlist", "error"));
    } finally {
      setLoading(false);
    }
  }, [accountId, dispatch]);

  useEffect(() => {
    loadWishlist();
  }, [loadWishlist]);

  const handleRemove = async (artworkId) => {
    try {
      await transactionService.toggleWishlist(artworkId);
      dispatch(showToast("Removed from wishlist"));
      loadWishlist();
    } catch (err) {
      dispatch(showToast("Failed to update wishlist", "error"));
    }
  };

  if (!accountId) {
    return (
      <div className="wishlist-page">
        <h1>Wishlist</h1>
        <EmptyState message="Sign in to view your wishlist" />
      </div>
    );
  }

  return (
    <div className="wishlist-page">
      <h1>Wishlist</h1>

      {loading && <div className="spinner" role="status" aria-label="loading" />}

      {!loading && items.length === 0 && (
        <EmptyState
          message="Your wishlist is empty"
          description="Browse the marketplace and save artworks you love"
        />
      )}

      {!loading && items.length > 0 && (
        <div className="wishlist-grid">
          {items.map((artwork) => (
            <div key={artwork.id} className="wishlist-card">
              <img src={artwork.mediaUrl} alt={artwork.title} />
              <h3>{artwork.title}</h3>
              <p>by {artwork.artistName}</p>
              <p className="price">${artwork.price}</p>
              <button type="button" onClick={() => handleRemove(artwork.id)}>
                Remove
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}