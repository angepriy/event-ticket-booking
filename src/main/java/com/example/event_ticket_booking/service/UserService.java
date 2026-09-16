package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.CreateUserRequestDto;
import com.example.event_ticket_booking.dto.CreateUserResponseDto;
import com.example.event_ticket_booking.dto.UpdateUserRequestDto;
import com.example.event_ticket_booking.dto.UpdateUserResponseDto;
import com.example.event_ticket_booking.entity.User;
import jakarta.validation.Valid;

import java.util.List;

public  interface  UserService {

    CreateUserResponseDto createUser(CreateUserRequestDto request);
    List<CreateUserResponseDto> getAllUsers();
    CreateUserResponseDto findUserById(Long id);
    UpdateUserResponseDto updateUser(
            Long id,
            UpdateUserRequestDto request
    );

    void deleteUserById(Long id);
}
