package com.example.event_ticket_booking.service;

import com.example.event_ticket_booking.dto.CreateEventRequestDto;
import com.example.event_ticket_booking.dto.CreateEventResponseDto;
import com.example.event_ticket_booking.dto.EventPageResponseDto;
import com.example.event_ticket_booking.dto.UpdateEventRequestDto;
import org.springframework.data.domain.Page;


import java.util.List;


public interface EventService {
    CreateEventResponseDto createEvent(CreateEventRequestDto request);
    List<CreateEventResponseDto> getAllEvents();
    CreateEventResponseDto findEventById(Long id);
    UpdateEventResponseDto updateEvent(
            Long id,
            UpdateEventRequestDto request);

    void deleteEventById(Long id);

    EventPageResponseDto searchEvents(
            String name,
            String place,
            int page,
            int size,
            String sortBy,
            String sortDir);

    void completeEvent(Long id);

    void cancelEvent(Long id);

}
