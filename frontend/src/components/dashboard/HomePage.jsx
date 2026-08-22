import React, { useEffect } from "react";
import { Link } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { fetchMarketplace } from "../../store/slices/artworkSlice";

// Landing dashboard for authenticated users.
export default function HomePage() {
  const dispatch = useDispatch();
  const { items } = useSelector((state) => state.artwork);
  const { role } = useSelector((state) => state.auth);

  useEffect(() => {
    dispatch(fetchMarketplace({}));
  }, [dispatch]);

  const featured = items.filter((item) => item.availabilityStatus === "AVAILABLE").slice(0, 6);

  return (
    <div className="home-page">
      <section className="hero">
        <span className="hero-tag">The Digital Art Marketplace</span>
        <h1>Where Art Meets the Digital World</h1>
        <p>
          Discover, buy, and sell extraordinary digital artworks. Connect with visionary artists
          and build your collection.
        </p>
        <Link to="/marketplace">Explore Marketplace</Link>
        {role === "DIGITAL_ARTIST" && <Link to="/marketplace">Upload Art</Link>}
      </section>

      {featured.length > 0 && (
        <section className="featured-artworks">
          <h2>Featured Artworks</h2>
          <div className="featured-grid">
            {featured.map((artwork) => (
              <div key={artwork.id} className="featured-card">
                <img src={artwork.mediaUrl} alt={artwork.title} />
                <span className="badge">{artwork.category}</span>
                <h3>{artwork.title}</h3>
                <p>{artwork.artistName}</p>
                <p>${artwork.price}</p>
                <p>{artwork.likeCount} likes</p>
              </div>
            ))}
          </div>
        </section>
      )}

      <section className="why-artifyhub">
        <h2>Why ArtifyHub</h2>
        <div className="feature-cards">
          <div className="feature-card">
            <h3>Artist Portfolios</h3>
            <p>Build a personal portfolio showcasing your work and grow a dedicated following.</p>
          </div>
          <div className="feature-card">
            <h3>Secure Marketplace</h3>
            <p>Every transaction is protected end-to-end, so buying and selling art is safe.</p>
          </div>
          <div className="feature-card">
            <h3>Social Features</h3>
            <p>Like, wishlist, and follow your favorite artists to stay close to their work.</p>
          </div>
        </div>
      </section>
    </div>
  );
}