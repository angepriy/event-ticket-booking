package com.example.event_ticket_booking.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class CreateEventRequestDto {

    @NotBlank(message = "Event name is required")
    private String name;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;

    @NotNull(message = "Event time is required")
    private LocalTime eventTime;

    @NotNull(message = "Ticket price is required")
    @DecimalMin(value = "1.0", message = "Ticket price must be greater than 0")
    private BigDecimal ticketPrice;

    @NotNull(message = "Total tickets are required")
    @Min(value = 1, message = "Minimum 1 ticket required")
    private Integer totalTickets;

    @NotBlank(message = "Event place is required")
    private String place;
}
