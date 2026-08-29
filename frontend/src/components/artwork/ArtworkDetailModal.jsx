import React from "react";
import { useSelector } from "react-redux";

// Modal view of a single artwork with like and purchase actions.
export default function ArtworkDetailModal({ artwork, onLike, onBuy, onClose }) {
  const { role } = useSelector((state) => state.auth);

  if (!artwork) return null;

  return (
    <div className="artwork-detail-modal">
      <div className="modal-content">
        <h2>{artwork.title}</h2>

        {artwork.mediaUrl && <img src={artwork.mediaUrl} alt={artwork.title} />}

        <span className="badge category-badge">{artwork.category}</span>
        <span className={`badge status-badge status-${artwork.availabilityStatus?.toLowerCase()}`}>
          {artwork.availabilityStatus}
        </span>

        <p className="description">{artwork.description}</p>
        <p className="tags">{artwork.tags}</p>

        <p className="price">${artwork.price}</p>

        <p className="artist-name">{artwork.artistName}</p>

        <p>{artwork.likeCount} likes</p>
        <p>{artwork.viewCount} views</p>

        <button type="button" onClick={onLike}>
          Like
        </button>

        {role === "ART_COLLECTOR" && artwork.availabilityStatus === "AVAILABLE" && (
          <button
            type="button"
            onClick={() => {
              onBuy();
              onClose();
            }}
          >
            Purchase
          </button>
        )}

        <button type="button" onClick={onClose}>
          Close
        </button>
      </div>
    </div>
  );
}
