import React, { useState } from "react";
import { useDispatch } from "react-redux";
import { createArtwork } from "../../services/artworkService";
import { showToast } from "../../store/slices/uiSlice";

const CATEGORY_OPTIONS = [
  "Illustration",
  "Anime",
  "UI/UX Design",
  "Concept Art",
  "3D Art",
  "NFT Art",
  "Pixel Art",
];

// Modal form for publishing a new artwork listing.
export default function ArtworkForm({ onClose }) {
  const dispatch = useDispatch();

  const [mediaUrl, setMediaUrl] = useState("");
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [price, setPrice] = useState("");
  const [category, setCategory] = useState(CATEGORY_OPTIONS[0]);
  const [tags, setTags] = useState("");
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!title || !price || !mediaUrl) {
      dispatch(showToast("Fill in all required fields", "error"));
      return;
    }

    setLoading(true);
    try {
      await createArtwork({
        title,
        description,
        price: Number(price),
        mediaUrl,
        category,
        tags,
      });
      dispatch(showToast("Artwork uploaded successfully! \uD83C\uDF89"));
      onClose();
    } catch (err) {
      const message =
        err.response?.data?.message || err.response?.data?.error || "Failed to upload artwork";
      dispatch(showToast(message, "error"));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="artwork-form-modal">
      <div className="modal-content">
        <h2>{"\uD83C\uDFA8 Upload Artwork"}</h2>

        <form onSubmit={handleSubmit}>
          <input
            type="text"
            placeholder="https://..."
            value={mediaUrl}
            onChange={(e) => setMediaUrl(e.target.value)}
          />

          {mediaUrl && (
            <img src={mediaUrl} alt="Artwork preview" className="artwork-preview" />
          )}

          <input
            type="text"
            placeholder="Artwork title"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            required
          />

          <textarea
            placeholder="Describe your artwork..."
            value={description}
            onChange={(e) => setDescription(e.target.value)}
          />

          <input
            type="number"
            placeholder="29.99"
            value={price}
            onChange={(e) => setPrice(e.target.value)}
            required
          />

          <select value={category} onChange={(e) => setCategory(e.target.value)}>
            {CATEGORY_OPTIONS.map((option) => (
              <option key={option} value={option}>
                {option}
              </option>
            ))}
          </select>

          <input
            type="text"
            placeholder="fantasy, dark, portrait..."
            value={tags}
            onChange={(e) => setTags(e.target.value)}
          />

          <button type="submit" disabled={loading}>
            {loading ? "Uploading..." : "Publish Artwork"}
          </button>
        </form>
      </div>
    </div>
  );
}