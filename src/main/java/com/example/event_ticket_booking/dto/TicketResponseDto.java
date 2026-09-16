package com.example.event_ticket_booking.dto;


import com.example.event_ticket_booking.entity.TicketStatus;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TicketResponseDto {
    private Long id;

    private String ticketNumber;

    private String attendeeName;

    private String attendeeEmail;

    private TicketStatus ticketStatus;
}
