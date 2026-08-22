import api from "./api";

// Artwork CRUD and engagement API calls.

export const getArtworks = () => {
  return api.get("/artworks/explore");
};

export const searchArtworks = (params) => {
  return api.get("/artworks/search", { params });
};

export const createArtwork = (data) => {
  return api.post("/artworks", data);
};

export const updateArtworkStatus = (id, newStatus) => {
  return api.put(`/artworks/${id}/status`, null, { params: { newStatus } });
};

export const toggleLike = (id) => {
  return api.post(`/artworks/${id}/like`);
};

export const recordView = (id) => {
  return api.post(`/artworks/${id}/view`);
};

export const getTrending = () => {
  return api.get("/artworks/trending");
};

export const getMostLiked = () => {
  return api.get("/artworks/most-liked");
};