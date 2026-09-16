package com.example.event_ticket_booking.exception;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class ValidationErrorResponseDto {
    private int status;
    private String message;
    private Map<String,String> errors;
}
