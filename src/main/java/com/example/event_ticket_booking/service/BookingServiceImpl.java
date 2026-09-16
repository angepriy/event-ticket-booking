package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.BookingSummaryResponseDto;
import com.example.event_ticket_booking.dto.CreateBookingRequestDto;
import com.example.event_ticket_booking.dto.CreateBookingResponseDto;
import com.example.event_ticket_booking.dto.TicketRequestDto;
import com.example.event_ticket_booking.entity.*;
import com.example.event_ticket_booking.exception.ResourceNotFoundException;
import com.example.event_ticket_booking.exception.TicketsNotAvailableException;
import com.example.event_ticket_booking.mapper.BookingMapper;
import com.example.event_ticket_booking.repository.BookingRepository;
import com.example.event_ticket_booking.repository.EventRepository;
import com.example.event_ticket_booking.repository.TicketRepository;
import com.example.event_ticket_booking.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final BookingMapper bookingMapper;
    private final TicketRepository ticketRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            EventRepository eventRepository,
            BookingMapper bookingMapper,
            TicketRepository ticketRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
        this.bookingMapper = bookingMapper;
        this.ticketRepository = ticketRepository;
    }

    @Override
    @Transactional
    public CreateBookingResponseDto createBooking(
            CreateBookingRequestDto request) {

        User loggedInUser = getLoggedInUser();

        boolean isAdmin = loggedInUser.getRole() == Role.ADMIN;

        if (!isAdmin &&
                !request.getUserId().equals(loggedInUser.getId())) {

            throw new AccessDeniedException(
                    "You can only create booking for yourself"
            );
        }

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id "
                                        + request.getUserId()
                                        + " not found"
                        ));

        Event event = eventRepository
                .findById(request.getEventId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id "
                                        + request.getEventId()
                                        + " not found"
                        ));

        if (event.getStatus() != EventStatus.UPCOMING) {

            throw new IllegalArgumentException(
                    "Booking is not allowed for this event"
            );
        }

        int requestedTickets =
                request.getTickets().size();

        if (requestedTickets >
                event.getAvailableTickets()) {

            throw new TicketsNotAvailableException(
                    "Only "
                            + event.getAvailableTickets()
                            + " tickets are available"
            );
        }

        BigDecimal totalAmount =
                event.getTicketPrice()
                        .multiply(
                                BigDecimal.valueOf(
                                        requestedTickets
                                )
                        );

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setEvent(event);
        booking.setTotalAmount(totalAmount);
        booking.setPaymentStatus(PaymentStatus.PAID);
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setBookingDate(LocalDateTime.now());


        // Create tickets
        for (TicketRequestDto ticketRequest :
                request.getTickets()) {

            Ticket ticket = new Ticket();

            ticket.setTicketNumber(
                    "TKT-" + UUID.randomUUID()
            );

            ticket.setAttendeeName(
                    ticketRequest.getAttendeeName()
            );

            ticket.setAttendeeEmail(
                    ticketRequest.getAttendeeEmail()
            );

            ticket.setTicketStatus(
                    TicketStatus.ACTIVE
            );

            ticket.setBooking(booking);

            booking.getTickets().add(ticket);
        }


        // Reduce available tickets
        event.setAvailableTickets(
                event.getAvailableTickets()
                        - requestedTickets
        );

        eventRepository.save(event);

        Booking savedBooking =
                bookingRepository.save(booking);

        return bookingMapper.mapToDto(savedBooking);
    }




    @Override
    @Transactional(readOnly = true)
    public List<CreateBookingResponseDto> getAllBookings() {

        User loggedInUser = getLoggedInUser();

        if (loggedInUser.getRole() != Role.ADMIN) {

            throw new AccessDeniedException(
                    "Only ADMIN can view all bookings"
            );
        }

        List<Booking> bookings =
                bookingRepository.findAll();

        return bookings.stream()
                .map(bookingMapper::mapToDto)
                .toList();
    }





    @Override
    @Transactional(readOnly = true)
    public CreateBookingResponseDto findBookingById(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found with id: "
                                                + id
                                ));

        User loggedInUser = getLoggedInUser();

        boolean isAdmin =
                loggedInUser.getRole() == Role.ADMIN;



        if (!isAdmin &&
                !booking.getUser().getId()
                        .equals(loggedInUser.getId())) {

            throw new AccessDeniedException(
                    "You are not allowed to view this booking"
            );
        }

        return bookingMapper.mapToDto(booking);
    }


    @Override
    @Transactional
    public void cancelBooking(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found with id: "
                                                + id
                                ));

        User loggedInUser = getLoggedInUser();

        boolean isAdmin =
                loggedInUser.getRole() == Role.ADMIN;


        if (!isAdmin &&
                !booking.getUser().getId()
                        .equals(loggedInUser.getId())) {

            throw new AccessDeniedException(
                    "You are not allowed to cancel this booking"
            );
        }


        if (booking.getBookingStatus()
                == BookingStatus.CANCELLED) {

            throw new IllegalStateException(
                    "Booking is already cancelled"
            );
        }


        Event event = booking.getEvent();


        if (event.getStatus()
                != EventStatus.UPCOMING) {

            throw new IllegalStateException(
                    "Booking cannot be cancelled because event is "
                            + event.getStatus()
                            .name()
                            .toLowerCase()
            );
        }


        int activeTickets = 0;


        for (Ticket ticket :
                booking.getTickets()) {

            if (ticket.getTicketStatus()
                    == TicketStatus.ACTIVE) {

                ticket.setTicketStatus(
                        TicketStatus.CANCELLED
                );

                activeTickets++;
            }
        }


        // Return cancelled tickets to availability
        event.setAvailableTickets(
                event.getAvailableTickets()
                        + activeTickets
        );


        booking.setBookingStatus(
                BookingStatus.CANCELLED
        );


        eventRepository.save(event);

        bookingRepository.save(booking);
    }



    @Override
    @Transactional(readOnly = true)
    public List<BookingSummaryResponseDto>
    getBookingsByUserId(Long userId) {

        User loggedInUser = getLoggedInUser();

        boolean isAdmin =
                loggedInUser.getRole() == Role.ADMIN;



        if (!isAdmin &&
                !loggedInUser.getId().equals(userId)) {

            throw new AccessDeniedException(
                    "You are not allowed to view these bookings"
            );
        }


        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id "
                                        + userId
                                        + " not found"
                        ));


        List<Booking> bookings =
                bookingRepository.findByUserId(userId);


        return bookings.stream()
                .map(bookingMapper::mapToSummaryDto)
                .toList();
    }



    @Override
    @Transactional(readOnly = true)
    public List<BookingSummaryResponseDto>
    getBookingsByEventId(Long eventId) {

        User loggedInUser = getLoggedInUser();

        if (loggedInUser.getRole() != Role.ADMIN) {

            throw new AccessDeniedException(
                    "Only ADMIN can view bookings by event"
            );
        }


        eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id "
                                        + eventId
                                        + " not found"
                        ));


        List<Booking> bookings =
                bookingRepository.findByEventId(eventId);


        return bookings.stream()
                .map(bookingMapper::mapToSummaryDto)
                .toList();
    }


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
