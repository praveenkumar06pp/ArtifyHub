import React, { useEffect, useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import * as transactionService from "../../services/transactionService";
import { showToast } from "../../store/slices/uiSlice";
import EmptyState from "../common/EmptyState";

// Purchase history view (My Vault) for the authenticated collector.
export default function TransactionList() {
  const dispatch = useDispatch();
  const accountId = useSelector((state) => state.auth.accountId);

  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    if (!accountId) return;

    let isMounted = true;

    const loadTransactions = async () => {
      setLoading(true);
      try {
        const response = await transactionService.getMyTransactions();
        if (isMounted) setItems(response?.data ?? []);
      } catch (err) {
        dispatch(showToast("Failed to load purchases", "error"));
      } finally {
        if (isMounted) setLoading(false);
      }
    };

    loadTransactions();

    return () => {
      isMounted = false;
    };
  }, [accountId, dispatch]);

  if (!accountId) {
    return (
      <div className="transaction-list-page">
        <h1>My Vault</h1>
        <EmptyState message="Sign in to view your vault" />
      </div>
    );
  }

  return (
    <div className="transaction-list-page">
      <h1>My Vault</h1>

      {loading && <div className="spinner" role="status" aria-label="loading" />}

      {!loading && items.length === 0 && (
        <EmptyState
          message="No purchases yet"
          description="Browse the marketplace to buy artworks and build your collection."
        />
      )}

      {!loading && items.length > 0 && (
        <div className="transaction-grid">
          {items.map((tx) => (
            <div key={tx.id} className="transaction-card">
              <img src={tx.artworkMediaUrl} alt={tx.artworkTitle || `Artwork #${tx.artworkId}`} />
              <h3>{tx.artworkTitle || `Artwork #${tx.artworkId}`}</h3>
              <p className="price">${tx.transactionAmount}</p>
              <span className="badge">Owned</span>
              <p className="purchase-date">
                {new Date(tx.purchaseDate).toLocaleDateString()}
              </p>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
