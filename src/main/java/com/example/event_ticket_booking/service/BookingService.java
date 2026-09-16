package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.BookingSummaryResponseDto;
import com.example.event_ticket_booking.dto.CreateBookingRequestDto;
import com.example.event_ticket_booking.dto.CreateBookingResponseDto;

import java.util.List;

public  interface BookingService {
    CreateBookingResponseDto createBooking(
            CreateBookingRequestDto request);
    List<CreateBookingResponseDto> getAllBookings();

    CreateBookingResponseDto findBookingById(Long id);

    void cancelBooking(Long id);

    List<BookingSummaryResponseDto> getBookingsByUserId(Long userId);

    List<BookingSummaryResponseDto> getBookingsByEventId(Long eventId);
}
