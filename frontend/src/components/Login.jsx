import React, { useState } from "react";
import { useDispatch } from "react-redux";
import { useNavigate, useLocation } from "react-router-dom";
import { login, register } from "../../services/authService";
import { setAuth } from "../../store/slices/authSlice";
import { showToast } from "../../store/slices/uiSlice";

// Combined authentication and registration entry page that toggles between
// Sign In and Create Account modes.
export default function Login() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const location = useLocation();

  const [mode, setMode] = useState("signin"); // defaults to Sign In tab
  const [loading, setLoading] = useState(false);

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
          aria-label="Sign In tab"
          className={mode === "signin" ? "active" : ""}
          onClick={() => setMode("signin")}
        >
          Sign In
        </button>
        <button
          type="button"
          aria-label="Create Account tab"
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

        <input
          type="password"
          placeholder="Enter your password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />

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
