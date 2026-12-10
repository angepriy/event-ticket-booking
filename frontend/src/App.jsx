
import "./App.css";
import ExploreEvents from "./pages/ExploreEvents";

function App() {
  return (
    <div className="app">
      <nav className="navbar">
        <a href="/" className="logo">
          <span className="logo-icon">E</span>
          <span>
            Event<span className="logo-highlight">Sphere</span>
          </span>
        </a>

        <div className="nav-links">
          <a href="#home">Home</a>
          <a href="#events">Explore Events</a>
          <a href="#about">About</a>
        </div>

        <div className="nav-actions">
          <button className="login-btn">Login</button>
          <button className="signup-btn">Get Started</button>
        </div>
      </nav>

      <main>
        <section className="hero" id="home">
          <div className="hero-content">
            <div className="eyebrow">
              <span className="live-dot"></span>
              YOUR NEXT EXPERIENCE STARTS HERE
            </div>

            <h1>
              Make Moments.
              <br />
              <span>Find Your Event.</span>
            </h1>

            <p>
              Discover unforgettable concerts, festivals, workshops and
              experiences. Find your people and book your next adventure.
            </p>

            <div className="hero-actions">
              <a href="#events" className="primary-btn">
                Explore Events <span>↗</span>
              </a>

              <a href="#about" className="secondary-btn">
                Discover More
              </a>
            </div>

            <div className="hero-stats">
              <div>
                <strong>100+</strong>
                <span>Experiences</span>
              </div>
              <div>
                <strong>50+</strong>
                <span>Event Hosts</span>
              </div>
              <div>
                <strong>10K+</strong>
                <span>Happy Moments</span>
              </div>
            </div>
          </div>

          <div className="hero-visual">
            <div className="visual-glow"></div>

            <div className="hero-image">
              <div className="image-overlay">
                <span className="image-tag">FEATURED EXPERIENCE</span>
                <h2>
                  Live the
                  <br />
                  Music.
                </h2>
                <p>Feel every beat. Create every memory.</p>
              </div>
            </div>

            <div className="floating-card">
              <span className="floating-icon">✦</span>
              <div>
                <strong>Unforgettable nights</strong>
                <span>Start with one ticket.</span>
              </div>
            </div>
          </div>
        </section>

        <div id="events">
          <ExploreEvents />
        </div>
      </main>

      <footer id="about">
        <span>EventSphere © 2026</span>
        <span>Discover. Connect. Experience.</span>
      </footer>
    </div>
  );
}

export default App;
