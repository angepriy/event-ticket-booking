package com.example.event_ticket_booking.controller;


import com.example.event_ticket_booking.dto.CreateEventRequestDto;
import com.example.event_ticket_booking.dto.CreateEventResponseDto;
import com.example.event_ticket_booking.dto.EventPageResponseDto;
import com.example.event_ticket_booking.dto.UpdateEventRequestDto;
import com.example.event_ticket_booking.service.EventService;
import com.example.event_ticket_booking.service.UpdateEventResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateEventResponseDto createEvent(
            @Valid @RequestBody CreateEventRequestDto request
    ){
        return eventService.createEvent(request);

    }

    @GetMapping
    public ResponseEntity<EventPageResponseDto> getEvents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String place,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "eventDate") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        EventPageResponseDto events =
                eventService.searchEvents(
                        name,
                        place,
                        page,
                        size,
                        sortBy,
                        sortDir
                );

        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateEventResponseDto> getEventById(
            @PathVariable Long id) {

        CreateEventResponseDto event =
                eventService.findEventById(id);

        return ResponseEntity.ok(event);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateEventResponseDto> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEventRequestDto request) {

        UpdateEventResponseDto updatedEvent =
                eventService.updateEvent(id, request);

        return ResponseEntity.ok(updatedEvent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEvent(
            @PathVariable Long id) {

        eventService.deleteEventById(id);

        return ResponseEntity.ok(
                "Event deleted successfully"
        );
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<String> completeEvent(
            @PathVariable Long id) {

        eventService.completeEvent(id);

        return ResponseEntity.ok("Event completed successfully");
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<String> cancelEvent(
            @PathVariable Long id) {

        eventService.cancelEvent(id);

        return ResponseEntity.ok("Event cancelled successfully");
    }
}
