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

export default api;