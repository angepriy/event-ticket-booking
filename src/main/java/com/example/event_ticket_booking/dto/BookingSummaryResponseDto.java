package com.example.event_ticket_booking.dto;


import com.example.event_ticket_booking.entity.BookingStatus;
import com.example.event_ticket_booking.entity.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class BookingSummaryResponseDto {
    private Long id;
    private Long userId;
    private Long eventId;
    private BigDecimal totalAmount;
    private PaymentStatus paymentStatus;
    private BookingStatus bookingStatus;
    private int ticketCount;
}
