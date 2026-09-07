import axios from "axios";

// Shared Axios instance used by all other services.
const api = axios.create({
  baseURL: "http://localhost:8080/api",
});

// Request interceptor: reads the object stored at localStorage key "artify_auth",
// parses it as JSON, and injects the Authorization header "Bearer <token>"
// if a token property exists in the parsed object.
api.interceptors.request.use((config) => {
  try {
    const raw = localStorage.getItem("artify_auth");
    if (raw) {
      const parsed = JSON.parse(raw);
      if (parsed && parsed.token) {
        config.headers.Authorization = `Bearer ${parsed.token}`;
      }
    }
  } catch (e) {
    // Malformed/missing localStorage value — proceed without auth header.
  }
  return config;
});

// Response interceptor: if the backend rejects a request as unauthenticated/
// unauthorized (401 or 403), the stored session is stale — e.g. the account
// was deleted, the database was reset, or the token expired. Clear it and
// force a clean redirect to /login rather than leaving a zombie session
// displayed in the UI.
api.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error?.response?.status;

    if (status === 401 || status === 403) {
      const alreadyOnLogin = window.location.pathname === "/login";
      const isAuthRequest = error?.config?.url?.includes("/auth/");

      if (!alreadyOnLogin && !isAuthRequest) {
        localStorage.removeItem("artify_auth");
        window.location.href = "/login";
      }
    }

    return Promise.reject(error);
  }
);

export default api;