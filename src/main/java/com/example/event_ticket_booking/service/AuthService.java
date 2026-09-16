package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.AuthResponseDto;
import com.example.event_ticket_booking.dto.LoginRequestDto;
import com.example.event_ticket_booking.dto.RegisterRequestDto;
import com.example.event_ticket_booking.dto.RegisterResponseDto;

public interface AuthService {

    RegisterResponseDto register(RegisterRequestDto request);
    AuthResponseDto login(LoginRequestDto request);
}
