import { createSlice } from "@reduxjs/toolkit";

const initialState = {
  toasts: [],
};

const uiSlice = createSlice({
  name: "ui",
  initialState,
  reducers: {
    addToast(state, action) {
      state.toasts.push({ id: Date.now(), ...action.payload });
    },
    removeToast(state, action) {
      state.toasts = state.toasts.filter((toast) => toast.id !== action.payload);
    },
  },
});

export const { addToast, removeToast } = uiSlice.actions;

// Plain thunk (not createAsyncThunk): dispatches addToast immediately, then
// removeToast automatically after 3500ms.
export const showToast = (message, type = "success") => (dispatch) => {
  const id = Date.now();
  dispatch(addToast({ id, message, type }));
  setTimeout(() => {
    dispatch(removeToast(id));
  }, 3500);
};

export default uiSlice.reducer;