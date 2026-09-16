package com.example.event_ticket_booking.dto;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class UpdateEventRequestDto {
    private String name;

    private LocalDate eventDate;

    private LocalTime eventTime;

    private BigDecimal ticketPrice;

    private int totalTickets;

    private String place;
}
