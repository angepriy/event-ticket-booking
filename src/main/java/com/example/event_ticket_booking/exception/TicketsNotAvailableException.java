package com.example.event_ticket_booking.exception;

public class TicketsNotAvailableException extends RuntimeException {
    public TicketsNotAvailableException(String message) {
        super(message);
    }
}
