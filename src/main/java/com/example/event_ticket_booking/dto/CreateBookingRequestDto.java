package com.example.event_ticket_booking.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateBookingRequestDto {
    @NotNull(message = "User id is required")
    private Long userId;

    @NotNull(message = "Event id is required")
    private Long eventId;

    @NotEmpty(message = "Attendee list cannot be empty")
    @Valid
    private List<TicketRequestDto> tickets;

}
