package com.example.event_ticket_booking.repository;

import com.example.event_ticket_booking.entity.Booking;
import com.example.event_ticket_booking.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository  extends JpaRepository<Ticket, Long> {
}
