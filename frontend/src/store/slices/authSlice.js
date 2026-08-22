import { createSlice } from "@reduxjs/toolkit";

const AUTH_STORAGE_KEY = "artify_auth";

function loadInitialState() {
  const defaults = {
    token: null,
    role: null,
    accountId: null,
    email: null,
    username: null,
    avatarUrl: null,
  };

  try {
    const raw = localStorage.getItem(AUTH_STORAGE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      return { ...defaults, ...parsed };
    }
  } catch (e) {
    // Malformed stored value — fall back to defaults.
  }

  return defaults;
}

const authSlice = createSlice({
  name: "auth",
  initialState: loadInitialState(),
  reducers: {
    setAuth(state, action) {
      const { token, role, accountId, email, username, avatarUrl } = action.payload;
      state.token = token;
      state.role = role;
      state.accountId = accountId;
      state.email = email;
      state.username = username;
      state.avatarUrl = avatarUrl;
      localStorage.setItem(AUTH_STORAGE_KEY, JSON.stringify(action.payload));
    },
    logout(state) {
      state.token = null;
      state.role = null;
      state.accountId = null;
      state.email = null;
      state.username = null;
      state.avatarUrl = null;
      localStorage.removeItem(AUTH_STORAGE_KEY);
    },
  },
});

export const { setAuth, logout } = authSlice.actions;
export default authSlice.reducer;