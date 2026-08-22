// import React from "react";
// import { BrowserRouter, Routes, Route } from "react-router-dom";
// import Navbar from "./components/layout/Navbar";
// import ToastContainer from "./components/common/ToastContainer";
// import ProtectedRoute from "./components/common/ProtectedRoute";
// import Login from "./components/Login";
// import HomePage from "./components/dashboard/HomePage";
// import ArtworkList from "./components/artwork/ArtworkList";
// import WishlistPage from "./components/artwork/WishlistPage";
// import TransactionList from "./components/transaction/TransactionList";

// export default function App() {
//   return (
//     <BrowserRouter>
//       <Navbar />
//       <ToastContainer />
//       <Routes>
//         <Route path="/login" element={<Login />} />
//         <Route
//           path="/dashboard"
//           element={
//             <ProtectedRoute>
//               <HomePage />
//             </ProtectedRoute>
//           }
//         />
//         <Route
//           path="/marketplace"
//           element={
//             <ProtectedRoute>
//               <ArtworkList />
//             </ProtectedRoute>
//           }
//         />
//         <Route
//           path="/wishlist"
//           element={
//             <ProtectedRoute>
//               <WishlistPage />
//             </ProtectedRoute>
//           }
//         />
//         <Route
//           path="/my-vault"
//           element={
//             <ProtectedRoute>
//               <TransactionList />
//             </ProtectedRoute>
//           }
//         />
//         <Route path="/" element={<Login />} />
//       </Routes>
//     </BrowserRouter>
//   );
// }