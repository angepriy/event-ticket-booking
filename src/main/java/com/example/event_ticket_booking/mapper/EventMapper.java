package com.example.event_ticket_booking.mapper;


import com.example.event_ticket_booking.dto.CreateEventRequestDto;
import com.example.event_ticket_booking.dto.CreateEventResponseDto;
import com.example.event_ticket_booking.entity.Event;
import com.example.event_ticket_booking.service.UpdateEventResponseDto;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public Event mapToEvent(CreateEventRequestDto request) {

        Event event = new Event();

        event.setName(request.getName());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setTicketPrice(request.getTicketPrice());
        event.setTotalTickets(request.getTotalTickets());
        event.setPlace(request.getPlace());

        return event;
    }

    public CreateEventResponseDto mapToDto(Event event) {

        CreateEventResponseDto responseDto =
                new CreateEventResponseDto();

        responseDto.setId(event.getId());
        responseDto.setName(event.getName());
        responseDto.setEventDate(event.getEventDate());
        responseDto.setEventTime(event.getEventTime());
        responseDto.setTicketPrice(event.getTicketPrice());
        responseDto.setTotalTickets(event.getTotalTickets());
        responseDto.setAvailableTickets(event.getAvailableTickets());
        responseDto.setPlace(event.getPlace());
        responseDto.setStatus(event.getStatus());

        return responseDto;

    }

    public UpdateEventResponseDto mapToUpdateDto(Event event) {

        UpdateEventResponseDto responseDto =
                new UpdateEventResponseDto();

        responseDto.setId(event.getId());
        responseDto.setName(event.getName());
        responseDto.setEventDate(event.getEventDate());
        responseDto.setEventTime(event.getEventTime());
        responseDto.setTicketPrice(event.getTicketPrice());
        responseDto.setTotalTickets(event.getTotalTickets());
        responseDto.setAvailableTickets(event.getAvailableTickets());
        responseDto.setPlace(event.getPlace());
        responseDto.setStatus(event.getStatus());

        return responseDto;
    }
}
