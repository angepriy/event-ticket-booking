package com.example.event_ticket_booking.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    private LocalDate eventDate;

    private LocalTime eventTime;

    private BigDecimal ticketPrice;

    private int totalTickets;

    private int availableTickets;

    private String place;

    @Enumerated(EnumType.STRING)
    private EventStatus status;
}
