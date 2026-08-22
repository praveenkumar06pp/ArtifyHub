import React from "react";
import { useSelector } from "react-redux";

// Global toast notification overlay. Reads from the Redux ui.toasts slice.
export default function ToastContainer() {
  const toasts = useSelector((state) => state.ui.toasts);

  return (
    <div className="toast-container">
      {toasts.map((toast) => (
        <div key={toast.id} className={`toast toast-${toast.type}`}>
          {toast.message}
        </div>
      ))}
    </div>
  );
}