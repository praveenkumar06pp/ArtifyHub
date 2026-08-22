import React, { useState } from "react";

// Reusable search and filter toolbar.
export default function SearchFilterBar({ placeholder, filterOptions = [], onSearch, onFilter }) {
  const [query, setQuery] = useState("");

  const handleSubmit = (e) => {
    e.preventDefault();
    if (onSearch) onSearch(query);
  };

  const handleFilterChange = (e) => {
    if (onFilter) onFilter(e.target.value);
  };

  return (
    <div className="search-filter-bar">
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder={placeholder}
          value={query}
          onChange={(e) => setQuery(e.target.value)}
        />
        <button type="submit">Search</button>
      </form>
      {filterOptions.length > 0 && (
        <select onChange={handleFilterChange} defaultValue="">
          <option value="">All</option>
          {filterOptions.map((option) => (
            <option key={option} value={option}>
              {option}
            </option>
          ))}
        </select>
      )}
    </div>
  );
}