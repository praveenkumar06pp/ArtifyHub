import React from "react";
import { Link, useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { logout } from "../../store/slices/authSlice";

// Role-aware top navigation bar.
export default function Navbar() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { token, role, email, username } = useSelector((state) => state.auth);

  const isAuthenticated = !!token;
  const displayName = username || (email ? email.split("@")[0] : "");
  const roleLabel = role === "DIGITAL_ARTIST" ? "Artist" : role === "ART_COLLECTOR" ? "Collector" : "";

  const handleLogout = () => {
    dispatch(logout());
    navigate("/login");
  };

  return (
    <nav className="navbar">
      <Link to="/dashboard" className="navbar-brand">
        ArtifyHub
      </Link>

      {isAuthenticated && (
        <div className="navbar-links">
          <Link to="/dashboard">Home</Link>
          <Link to="/marketplace">Marketplace</Link>
          <Link to="/wishlist">Wishlist</Link>
          {role === "ART_COLLECTOR" && <Link to="/my-vault">My Vault</Link>}
        </div>
      )}

      <div className="navbar-user">
        {isAuthenticated ? (
          <>
            <span className="navbar-display-name">{displayName}</span>
            <span className="navbar-role-label">{roleLabel}</span>
            <button type="button" onClick={handleLogout}>
              Logout
            </button>
          </>
        ) : (
          <Link to="/login">Sign In</Link>
        )}
      </div>
    </nav>
  );
}