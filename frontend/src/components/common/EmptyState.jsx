import React from "react";

// Reusable empty state displayed when list data is absent.
// `message` is the primary (required) visible text. `description` is an
// optional secondary line used by screens that show a heading + explanation.
export default function EmptyState({ message, description, ctaText, onCtaClick }) {
  return (
    <div className="empty-state">
      <p>{message}</p>
      {description && <p className="empty-state-description">{description}</p>}
      {ctaText && onCtaClick && (
        <button type="button" className="empty-state-cta" onClick={onCtaClick}>
          {ctaText}
        </button>
      )}
    </div>
  );
}