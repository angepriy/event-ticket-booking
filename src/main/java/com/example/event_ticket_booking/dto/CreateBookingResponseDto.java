package com.example.event_ticket_booking.dto;


import com.example.event_ticket_booking.entity.BookingStatus;
import com.example.event_ticket_booking.entity.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class CreateBookingResponseDto {
    private Long id;

    private Long userId;

    private Long eventId;

    private BigDecimal totalAmount;

    private PaymentStatus paymentStatus;

    private BookingStatus bookingStatus;

    private LocalDateTime bookingDate;

    private int ticketCount;

    private List<TicketResponseDto> tickets;
}
