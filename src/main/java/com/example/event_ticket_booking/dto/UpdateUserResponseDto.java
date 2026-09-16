package com.example.event_ticket_booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
public class UpdateUserResponseDto {

    private Long id;

    private String name;
    private String email;
    private LocalDate dateOfBirth;
    private String contactNumber;
    private String address;
    private boolean active;
    private String message;
}
