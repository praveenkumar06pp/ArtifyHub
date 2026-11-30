# 🎨 ArtifyHub – Digital Art Marketplace

<p align="center">
  <b>A Digital Platform Connecting Artists and Art Collectors</b>
</p>

## 📌 Project Overview

**ArtifyHub** is a full-stack digital art marketplace designed to connect artists with art enthusiasts and collectors through an interactive online platform.

The application allows artists to showcase and manage their digital artwork, while users can explore, discover, like, comment on, wishlist, and purchase artworks.

The platform provides a secure and user-friendly environment for digital art transactions, artist engagement, and portfolio management.

## 🎯 Objectives

- Provide a digital marketplace for artists and art collectors.
- Allow artists to create and manage their portfolios.
- Enable users to discover and purchase digital artworks.
- Provide social interaction through likes, comments, and follows.
- Implement secure user authentication and authorization.
- Support responsive design and an accessible user experience.

## ✨ Key Features

### 👤 User Management
- User registration and login.
- Secure authentication using JWT.
- User profile management.
- Role-based access.

### 🎨 Artist Management
- Create and manage artist portfolios.
- Upload and manage artwork listings.
- Showcase creative collections.
- Monitor artwork engagement.

### 🖼️ Artwork Marketplace
- Browse and explore digital artworks.
- View artwork details.
- Like and comment on artworks.
- Add artworks to a wishlist.
- Purchase available artworks.

### 🔔 Engagement and Notifications
- Follow artists.
- Receive notifications.
- Interact with artists and collectors.
- Track artwork views, likes, and sales.

### 🔐 Security
- JWT-based authentication.
- Protected application endpoints.
- Secure access management.
- Backend validation and authorization.

## 🛠️ Technology Stack

| Component | Technologies |
|---|---|
| Frontend | React.js |
| Programming Language | JavaScript |
| API Communication | Axios |
| State Management | Redux Toolkit |
| Styling | CSS |
| Backend | Java, Spring Boot |
| ORM | Spring Data JPA |
| Database | Relational Database (as configured) |
| Authentication | JWT |
| API Architecture | RESTful APIs |
| Build Tool | Maven |

## 🏗️ System Architecture

ArtifyHub follows a full-stack client-server architecture.

**1. Frontend Layer**
- React components.
- Redux Toolkit slices.
- Axios API services.
- Responsive user interface.
- CSS styling.

**2. Backend Layer**
- Spring Boot application.
- REST controllers.
- Service classes.
- Repository interfaces.
- JPA entities.
- Security configuration.
- JWT authentication components.
- Data Transfer Objects (DTOs).

**3. Database Layer**

The database manages user accounts, artist profiles, artwork information, transactions, and social interactions.

## 📂 Main Project Modules

The application includes the following domain entities:

- `PlatformAccount` – Manages user account information.
- `ArtistPortfolio` – Stores artist portfolio details.
- `ArtworkListing` – Manages artwork information.
- `ArtTransaction` – Handles artwork transactions.
- `ArtworkLike` – Maintains artwork likes.
- `ArtistFollow` – Manages artist-follow relationships.
- `ArtworkComment` – Stores comments on artworks.
- `WishlistItem` – Manages users' wishlists.
- `Notification` – Handles user notifications.

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Node.js and npm
- Java Development Kit (JDK)
- Apache Maven
- Git
- A supported relational database

### 1. Clone the Repository

```bash
git clone https://github.com/praveenkumar06pp/ArtifyHub.git
```

```bash
cd ArtifyHub
```

### 2. Frontend Setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the frontend application:

```bash
npm run dev
```

### 3. Backend Setup

Navigate to the backend directory:

```bash
cd backend
```

Configure the database connection and application properties.

Build the backend:

```bash
mvn clean install
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

**Note:** The frontend and backend folder names and commands should match your actual project structure. Configure database credentials and environment variables before running the application.

## 🔒 Security Considerations

- Authentication through JWT.
- Protected API resources.
- Role-based authorization.
- Secure handling of user information.
- Validation of user inputs.
- Avoid committing passwords, API keys, or database credentials to GitHub.

## 🚀 Future Enhancements

- AI-powered artwork recommendations.
- Advanced artwork search and filtering.
- Online payment gateway integration.
- Artist analytics dashboard.
- Personalized user recommendations.
- Enhanced digital artwork protection.
- Improved notification and messaging features.

## 🎓 Project Information

**Project Name:** ArtifyHub

**Project Type:** Full Stack Web Application

**Domain:** Digital Art Marketplace

**Developed By:** PRAVEENKUMAR P

**GitHub Repository:** https://github.com/praveenkumar06pp/ArtifyHub

## 📜 Conclusion

ArtifyHub provides a digital platform that brings artists and art collectors together. By combining modern frontend technologies with a secure Spring Boot backend, the application supports artwork discovery, artist portfolio management, social engagement, and digital transactions.

The project demonstrates the practical implementation of full-stack web development, REST API integration, database management, and secure authentication.

---

<p align="center">
  <b>🎨 ArtifyHub – Discover Art. Connect with Artists. Celebrate Creativity.</b>
</p>
