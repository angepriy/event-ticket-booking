package com.example.event_ticket_booking.controller;

import com.example.event_ticket_booking.dto.BookingSummaryResponseDto;
import com.example.event_ticket_booking.dto.CreateBookingRequestDto;
import com.example.event_ticket_booking.dto.CreateBookingResponseDto;
import com.example.event_ticket_booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Create booking
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateBookingResponseDto createBooking(
            @Valid @RequestBody CreateBookingRequestDto request) {

        return bookingService.createBooking(request);
    }

    // Get all bookings
    @GetMapping
    public ResponseEntity<List<CreateBookingResponseDto>> getAllBookings() {

        List<CreateBookingResponseDto> bookings =
                bookingService.getAllBookings();

        return ResponseEntity.ok(bookings);
    }

    // Get bookings of a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingSummaryResponseDto>> getBookingsByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByUserId(userId)
        );
    }

    // Get bookings for a specific event
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<BookingSummaryResponseDto>> getBookingsByEvent(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                bookingService.getBookingsByEventId(eventId)
        );
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<CreateBookingResponseDto> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.findBookingById(id)
        );
    }

    // Cancel booking
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelBooking(
            @PathVariable Long id) {

        bookingService.cancelBooking(id);

        return ResponseEntity.ok(
                "Booking cancelled successfully"
        );
    }
}