package com.example.event_ticket_booking.exception;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ErrorResponseDto {
    private int status;
    private String message;
}
