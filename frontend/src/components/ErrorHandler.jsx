import React from "react";

// Renders an error message string to the DOM. Returns null if error is falsy.
export default function ErrorHandler({ error }) {
  if (!error) {
    return null;
  }

  return <div className="error-message">{error}</div>;
}