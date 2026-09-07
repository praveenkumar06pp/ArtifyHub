import React, { useState } from "react";
import { useDispatch } from "react-redux";
import { useNavigate, useLocation } from "react-router-dom";
import { login, register } from "../services/authService";
import { setAuth } from "../store/slices/authSlice";
import { showToast } from "../store/slices/uiSlice";

// Simple inline eye / eye-off icons so no new npm package is needed.
function EyeIcon() {
  return (
    <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
      <path d="M1 12s4-7 11-7 11 7 11 7-4 7-11 7-11-7-11-7z" />
      <circle cx="12" cy="12" r="3" />
    </svg>
  );
}

function EyeOffIcon() {
  return (
    <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
      <path d="M17.94 17.94A10.94 10.94 0 0 1 12 19c-7 0-11-7-11-7a18.5 18.5 0 0 1 5.06-5.94M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 7 11 7a18.5 18.5 0 0 1-2.16 3.19m-6.72-1.07a3 3 0 1 1-4.24-4.24" />
      <line x1="1" y1="1" x2="23" y2="23" />
    </svg>
  );
}

// Combined authentication and registration entry page that toggles between
// Sign In and Create Account modes.
export default function Login() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const location = useLocation();

  const [mode, setMode] = useState("signin"); // defaults to Sign In tab
  const [loading, setLoading] = useState(false);
  const [showPassword, setShowPassword] = useState(false);

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [username, setUsername] = useState("");
  const [role, setRole] = useState("ART_COLLECTOR");
  const [artistBio, setArtistBio] = useState("");
  const [skills, setSkills] = useState("");

  const redirectPath = location.state?.from?.pathname || "/dashboard";

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      let response;
      if (mode === "signin") {
        response = await login({ email, password });
      } else {
        const payload = { email, password, role };
        if (username) payload.username = username;
        if (role === "DIGITAL_ARTIST") {
          payload.artistBio = artistBio;
          payload.skills = skills;
        }
        response = await register(payload);
      }

      dispatch(setAuth(response.data));
      dispatch(showToast(`Welcome, ${response.data.username || response.data.email}!`));
      navigate(redirectPath);
    } catch (err) {
      const message =
        err.response?.data?.message || err.response?.data?.error || "Something went wrong";
      dispatch(showToast(message, "error"));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="login-page">
      <h1>ArtifyHub</h1>

      <div className="login-tabs">
        <button
          type="button"
          aria-label="Show login form"
          className={mode === "signin" ? "active" : ""}
          onClick={() => setMode("signin")}
        >
          Sign In
        </button>
        <button
          type="button"
          aria-label="Show registration form"
          className={mode === "signup" ? "active" : ""}
          onClick={() => setMode("signup")}
        >
          Create Account
        </button>
      </div>

      <form onSubmit={handleSubmit}>
        {mode === "signup" && (
          <input
            type="text"
            placeholder="your_username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
          />
        )}

        <input
          type="email"
          placeholder="you@example.com"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <div className="password-field">
          <input
            type={showPassword ? "text" : "password"}
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
          <button
            type="button"
            className="password-toggle"
            aria-label={showPassword ? "Hide password" : "Show password"}
            onClick={() => setShowPassword((prev) => !prev)}
          >
            {showPassword ? <EyeOffIcon /> : <EyeIcon />}
          </button>
        </div>

        {mode === "signup" && (
          <div className="role-selection">
            <div
              role="button"
              tabIndex={0}
              className={`role-card ${role === "ART_COLLECTOR" ? "selected" : ""}`}
              onClick={() => setRole("ART_COLLECTOR")}
            >
              Art Collector
            </div>
            <div
              role="button"
              tabIndex={0}
              className={`role-card ${role === "DIGITAL_ARTIST" ? "selected" : ""}`}
              onClick={() => setRole("DIGITAL_ARTIST")}
            >
              Digital Artist
            </div>
          </div>
        )}

        {mode === "signup" && role === "DIGITAL_ARTIST" && (
          <>
            <textarea
              placeholder="Artist Bio"
              value={artistBio}
              onChange={(e) => setArtistBio(e.target.value)}
            />
            <input
              type="text"
              placeholder="Skills"
              value={skills}
              onChange={(e) => setSkills(e.target.value)}
            />
          </>
        )}

        <button type="submit" disabled={loading}>
          {loading ? "Please wait..." : "Sign In"}
        </button>
      </form>
    </div>
  );
}