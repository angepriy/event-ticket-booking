
import { useEffect, useState } from "react";
import { getEventById } from "../api/eventApi";
import "./EventDetails.css";

function EventDetails({ eventId, onBack }) {
  const [event, setEvent] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const fetchEvent = async () => {
      try {
        setLoading(true);
        setError("");

        const data = await getEventById(eventId);
        setEvent(data);
      } catch (err) {
        console.error(err);
        setError("Unable to load event details.");
      } finally {
        setLoading(false);
      }
    };

    fetchEvent();
  }, [eventId]);

  if (loading) {
    return <p className="details-message">Loading event details...</p>;
  }

  if (error || !event) {
    return (
      <div className="details-message">
        <p>{error || "Event not found."}</p>
        <button onClick={onBack}>Go Back</button>
      </div>
    );
  }

  const isBookable =
    event.status === "UPCOMING" && event.availableTickets > 0;

  return (
    <section className="event-details">
      <button className="back-button" onClick={onBack}>
        ← Back to Events
      </button>

      <div className="details-container">
        <div className="details-content">
          <span className="details-tag">{event.status}</span>

          <h1>{event.name}</h1>

          <p className="details-description">
            Get ready for an unforgettable experience.
          </p>

          <div className="details-info">
            <div>
              <span>LOCATION</span>
              <strong>{event.place}</strong>
            </div>

            <div>
              <span>EVENT DATE</span>
              <strong>{event.eventDate}</strong>
            </div>

            <div>
              <span>EVENT TIME</span>
              <strong>{event.eventTime}</strong>
            </div>

            <div>
              <span>AVAILABLE TICKETS</span>
              <strong>{event.availableTickets}</strong>
            </div>
          </div>

          <div className="details-booking">
            <div>
              <span>Ticket Price</span>
              <h2>₹{event.ticketPrice}</h2>
            </div>

            <button disabled={!isBookable}>
              {isBookable ? "Continue to Booking" : "Booking Unavailable"}
            </button>
          </div>
        </div>
      </div>
    </section>
  );
}

export default EventDetails;
