package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.entity.*;
import com.example.event_ticket_booking.exception.ResourceNotFoundException;
import com.example.event_ticket_booking.repository.BookingRepository;
import com.example.event_ticket_booking.repository.EventRepository;
import com.example.event_ticket_booking.repository.TicketRepository;
import com.example.event_ticket_booking.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public TicketServiceImpl(
            TicketRepository ticketRepository,
            EventRepository eventRepository,
            BookingRepository bookingRepository,
            UserRepository userRepository) {

        this.ticketRepository = ticketRepository;
        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void cancelTicket(Long ticketId) {


        //  FIND TICKET
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Ticket with id "
                                        + ticketId
                                        + " not found"
                        ));

        //  FIND LOGGED-IN USER

        User loggedInUser = getLoggedInUser();

        boolean isAdmin =
                loggedInUser.getRole() == Role.ADMIN;



        //  GET BOOKING


        Booking booking = ticket.getBooking();


        //  OWNERSHIP CHECK

        if (!isAdmin &&
                !booking.getUser().getId()
                        .equals(loggedInUser.getId())) {

            throw new AccessDeniedException(
                    "You are not allowed to cancel this ticket"
            );
        }



        //  CHECK TICKET STATUS


        if (ticket.getTicketStatus()
                == TicketStatus.CANCELLED) {

            throw new IllegalStateException(
                    "Ticket is already cancelled"
            );
        }

        if (ticket.getTicketStatus()
                == TicketStatus.USED) {

            throw new IllegalStateException(
                    "Used ticket cannot be cancelled"
            );
        }



        // CHECK BOOKING STATUS
        if (booking.getBookingStatus()
                == BookingStatus.CANCELLED) {

            throw new IllegalStateException(
                    "Ticket cannot be cancelled because booking is already cancelled"
            );
        }



        //  CHECK EVENT STATUS
        Event event = booking.getEvent();

        if (event.getStatus()
                != EventStatus.UPCOMING) {

            throw new IllegalStateException(
                    "Ticket cannot be cancelled because event is "
                            + event.getStatus()
                            .name()
                            .toLowerCase()
            );
        }



        //  CANCEL TICKET
        ticket.setTicketStatus(
                TicketStatus.CANCELLED
        );



        //  RESTORE EVENT TICKET

        event.setAvailableTickets(
                event.getAvailableTickets() + 1
        );



        //  CHECK REMAINING ACTIVE TICKETS

        long activeTickets =
                booking.getTickets()
                        .stream()
                        .filter(existingTicket ->
                                existingTicket.getTicketStatus()
                                        == TicketStatus.ACTIVE)
                        .count();



        if (activeTickets == 0) {

            booking.setBookingStatus(
                    BookingStatus.CANCELLED
            );

            bookingRepository.save(booking);
        }



        //  SAVE CHANGES


        ticketRepository.save(ticket);
        eventRepository.save(event);
    }


      // GET LOGGED-IN USER
    private User getLoggedInUser() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Logged-in user not found"
                        ));
    }
}