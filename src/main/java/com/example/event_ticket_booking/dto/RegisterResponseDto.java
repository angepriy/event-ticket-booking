package com.example.event_ticket_booking.dto;


import com.example.event_ticket_booking.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterResponseDto {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private boolean active;
    private String message;
}
