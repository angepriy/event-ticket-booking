
import { useEffect, useState } from "react";
import { getEvents } from "../api/eventApi";
import "./ExploreEvents.css";
import EventDetails from "./EventDetails";

function ExploreEvents() {
  const [selectedEventId, setSelectedEventId] = useState(null);
  const [events, setEvents] = useState([]);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [search, setSearch] = useState("");
  const [place, setPlace] = useState("");

  const fetchEvents = async () => {
    try {
      setLoading(true);
      setError("");

      const data = await getEvents(page, 5, search, place);

      setEvents(data.content || []);
      setTotalPages(data.totalPages || 0);
    } catch (err) {
      console.error("Events API error:", err);
      setError("Unable to load events. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchEvents();
  }, [page]);

  const handleSearch = (e) => {
    e.preventDefault();
    setPage(0);
    fetchEvents();
  };

  if (selectedEventId !== null) {
  return (
    <EventDetails
      eventId={selectedEventId}
      onBack={() => setSelectedEventId(null)}
    />
  );
}

  return (
    <section className="explore-section">
      <div className="explore-heading">
        <span className="section-tag">DISCOVER EXPERIENCES</span>
        <h1>Explore Events</h1>
        <p>Find your next unforgettable experience.</p>
      </div>

      <form className="event-search" onSubmit={handleSearch}>
        <input
          type="text"
          placeholder="Search event name..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />

        <input
          type="text"
          placeholder="Enter city..."
          value={place}
          onChange={(e) => setPlace(e.target.value)}
        />

        <button type="submit">Search Events</button>
      </form>

      {loading ? (
        <p className="event-message">Loading events...</p>
      ) : error ? (
        <p className="event-message error">{error}</p>
      ) : events.length === 0 ? (
        <p className="event-message">No events found.</p>
      ) : (
        <>
          <div className="events-grid">
            {events.map((event) => (
              <article className="event-card" key={event.id}>
                <div className="event-card-top">
                  <span className="event-category">
                    {event.status}
                  </span>

                  <span className="event-price">
                    ₹{event.ticketPrice}
                  </span>
                </div>

                <div className="event-card-content">
                  <h3>{event.name}</h3>

                  <p>📍 {event.place}</p>

                  <p>📅 {event.eventDate}</p>

                  <p>🕒 {event.eventTime}</p>

                  <p>
                    🎟️ {event.availableTickets} tickets available
                  </p>

                  {event.status === "CANCELLED" ? (
                    <button className="event-button cancelled" disabled>
                      Event Cancelled
                    </button>
                  ) : event.status === "UPCOMING" ? (
                   <button className="event-button"
                   onClick={() => setSelectedEventId(event.id)}
                  >
                  View Details
                 </button>
                 ) : (
                    <button className="event-button cancelled" disabled>
                      Event Completed
                    </button>
                  )}
                </div>
              </article>
            ))}
          </div>

          <div className="pagination">
            <button
              disabled={page === 0}
              onClick={() => setPage((previous) => previous - 1)}
            >
              Previous
            </button>

            <span>
              Page {page + 1} of {totalPages}
            </span>

            <button
              disabled={page + 1 >= totalPages}
              onClick={() => setPage((previous) => previous + 1)}
            >
              Next
            </button>
          </div>
        </>
      )}
    </section>
  );
}

export default ExploreEvents;
