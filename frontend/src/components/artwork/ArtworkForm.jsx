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

const MAX_FILE_SIZE_MB = 3;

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
  const [fileName, setFileName] = useState("");

  const handleFileSelect = (e) => {
    const file = e.target.files?.[0];
    if (!file) return;

    if (!file.type.startsWith("image/")) {
      dispatch(showToast("Please select an image file", "error"));
      return;
    }

    if (file.size > MAX_FILE_SIZE_MB * 1024 * 1024) {
      dispatch(showToast(`Image must be under ${MAX_FILE_SIZE_MB}MB`, "error"));
      return;
    }

    const reader = new FileReader();
    reader.onload = () => {
      setMediaUrl(reader.result); // base64 data URL
      setFileName(file.name);
    };
    reader.onerror = () => {
      dispatch(showToast("Failed to read image file", "error"));
    };
    reader.readAsDataURL(file);
  };

  const handleUrlChange = (e) => {
    setMediaUrl(e.target.value);
    setFileName("");
  };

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
          <label className="field-label">Upload Image from Device</label>
          <input type="file" accept="image/*" onChange={handleFileSelect} />
          {fileName && <p className="file-picked-name">Selected: {fileName}</p>}

          <div className="field-divider">
            <span>OR</span>
          </div>

          <label className="field-label">Paste Image URL</label>
          <input
            type="text"
            placeholder="https://..."
            value={fileName ? "" : mediaUrl}
            onChange={handleUrlChange}
            disabled={!!fileName}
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