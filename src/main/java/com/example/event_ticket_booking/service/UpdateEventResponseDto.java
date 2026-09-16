package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.entity.EventStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class UpdateEventResponseDto {
    private Long id;

    private String name;

    private LocalDate eventDate;

    private LocalTime eventTime;

    private BigDecimal ticketPrice;

    private int totalTickets;

    private int availableTickets;

    private String place;

    private EventStatus status;

    private String message;
}
