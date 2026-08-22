// Reusable mock Axios instance for use in component/service tests.
// Usage in a test file:
//   jest.mock("../../services/api", () => require("../../mocks/axios").default);
//   import mockApi from "../../mocks/axios";
//   mockApi.get.mockResolvedValueOnce({ data: [] });

const mockApi = {
  get: jest.fn(() => Promise.resolve({ data: {} })),
  post: jest.fn(() => Promise.resolve({ data: {} })),
  put: jest.fn(() => Promise.resolve({ data: {} })),
  delete: jest.fn(() => Promise.resolve({ data: {} })),
  interceptors: {
    request: { use: jest.fn() },
    response: { use: jest.fn() },
  },
};

export default mockApi;