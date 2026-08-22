import api from "./api";

// Transaction and social feature API calls.

export const getMyTransactions = () => {
  return api.get("/transactions/my-vault");
};

export const purchaseArtwork = (artworkId) => {
  return api.post("/transactions/purchase", null, { params: { artworkId } });
};

export const getWishlist = () => {
  return api.get("/social/wishlist");
};

export const toggleWishlist = (artworkId) => {
  return api.post(`/social/wishlist/${artworkId}`);
};