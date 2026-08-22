import { createSlice, createAsyncThunk } from "@reduxjs/toolkit";
import api from "../../services/api";

const initialState = {
  items: [],
  loading: false,
  error: null,
  searchQuery: "",
  activeCategory: "",
  sort: "",
};

// Decides which marketplace endpoint to call based on the params passed in.
export const fetchMarketplace = createAsyncThunk(
  "artwork/fetchAll",
  async (params = {}) => {
    const { keyword, category, minPrice, maxPrice, sort } = params;

    if (keyword || category || minPrice || maxPrice) {
      const response = await api.get("/artworks/search", {
        params: { keyword, category, minPrice, maxPrice },
      });
      return response.data;
    }

    if (sort === "trending") {
      const response = await api.get("/artworks/trending");
      return response.data;
    }

    if (sort === "liked") {
      const response = await api.get("/artworks/most-liked");
      return response.data;
    }

    const response = await api.get("/artworks/explore");
    return response.data;
  }
);

const artworkSlice = createSlice({
  name: "artwork",
  initialState,
  reducers: {
    setSearchQuery(state, action) {
      state.searchQuery = action.payload;
    },
    setActiveCategory(state, action) {
      state.activeCategory = action.payload;
    },
    setSort(state, action) {
      state.sort = action.payload;
    },
    updateItem(state, action) {
      const index = state.items.findIndex((item) => item.id === action.payload.id);
      if (index !== -1) {
        state.items[index] = action.payload;
      }
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(fetchMarketplace.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchMarketplace.fulfilled, (state, action) => {
        state.loading = false;
        state.items = action.payload;
      })
      .addCase(fetchMarketplace.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message;
      });
  },
});

export const { setSearchQuery, setActiveCategory, setSort, updateItem } = artworkSlice.actions;
export default artworkSlice.reducer;