package com.example.event_ticket_booking.service;


import com.example.event_ticket_booking.dto.CreateEventRequestDto;
import com.example.event_ticket_booking.dto.CreateEventResponseDto;
import com.example.event_ticket_booking.dto.EventPageResponseDto;
import com.example.event_ticket_booking.dto.UpdateEventRequestDto;
import com.example.event_ticket_booking.entity.Event;
import com.example.event_ticket_booking.entity.EventStatus;
import com.example.event_ticket_booking.exception.ResourceNotFoundException;
import com.example.event_ticket_booking.mapper.EventMapper;
import com.example.event_ticket_booking.repository.EventRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    public EventServiceImpl(EventRepository eventRepository,
                            EventMapper eventMapper) {
        this.eventRepository = eventRepository;
        this.eventMapper = eventMapper;
    }

    @Override
    public CreateEventResponseDto createEvent(CreateEventRequestDto request) {

        Event event = eventMapper.mapToEvent(request);

        event.setAvailableTickets(request.getTotalTickets());
        event.setStatus(EventStatus.UPCOMING);

        Event savedEvent = eventRepository.save(event);

        return eventMapper.mapToDto(savedEvent);
    }
    @Override
    public List<CreateEventResponseDto> getAllEvents() {

        List<Event> events = eventRepository.findAll();

        return events.stream()
                .map(eventMapper::mapToDto)
                .toList();
    }
    @Override
    public CreateEventResponseDto findEventById(Long id) {

        Event event = eventRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id " + id + " not found"
                        ));

        return eventMapper.mapToDto(event);
    }

    @Override
    public UpdateEventResponseDto updateEvent(
            Long id,
            UpdateEventRequestDto request) {

        Event existingEvent = eventRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id " + id + " not found"
                        ));

        int oldTotalTickets = existingEvent.getTotalTickets();
        int oldAvailableTickets =
                existingEvent.getAvailableTickets();

        existingEvent.setName(request.getName());
        existingEvent.setEventDate(request.getEventDate());
        existingEvent.setEventTime(request.getEventTime());
        existingEvent.setTicketPrice(request.getTicketPrice());
        existingEvent.setPlace(request.getPlace());

        int bookedTickets =
                oldTotalTickets - oldAvailableTickets;

        int newTotalTickets = request.getTotalTickets();

        if (newTotalTickets < bookedTickets) {
            throw new IllegalArgumentException(
                    "Total tickets cannot be less than already booked tickets"
            );
        }

        existingEvent.setTotalTickets(newTotalTickets);

        int newAvailableTickets =
                newTotalTickets - bookedTickets;

        existingEvent.setAvailableTickets(newAvailableTickets);

        Event savedEvent = eventRepository.save(existingEvent);

        UpdateEventResponseDto responseDto =
                eventMapper.mapToUpdateDto(savedEvent);

        responseDto.setMessage("Event updated successfully");

        return responseDto;
    }

    @Override
    public void deleteEventById(Long id) {

        Event event = eventRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id " + id + " not found"
                        ));

        eventRepository.delete(event);
    }
    @Override
    @Transactional(readOnly = true)
    public EventPageResponseDto searchEvents(
            String name,
            String place,
            int page,
            int size,
            String sortBy,
            String sortDir) {

        Sort.Direction direction;

        if ("desc".equalsIgnoreCase(sortDir)) {
            direction = Sort.Direction.DESC;
        } else {
            direction = Sort.Direction.ASC;
        }

        Sort sort = Sort.by(direction, sortBy);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Event> events =
                eventRepository.searchEvents(name, place, pageable);

        EventPageResponseDto response = new EventPageResponseDto();

        response.setContent(
                events.getContent()
                        .stream()
                        .map(eventMapper::mapToDto)
                        .toList()
        );

        response.setPage(events.getNumber());
        response.setSize(events.getSize());
        response.setTotalElements(events.getTotalElements());
        response.setTotalPages(events.getTotalPages());
        response.setFirst(events.isFirst());
        response.setLast(events.isLast());

        return response;
    }



    @Override
    public void completeEvent(Long id) {

        Event event = eventRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id " + id + " not found"
                        ));

        event.setStatus(EventStatus.COMPLETED);

        eventRepository.save(event);
    }

    @Override
    public void cancelEvent(Long id) {

        Event event = eventRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event with id " + id + " not found"
                        ));

        event.setStatus(EventStatus.CANCELLED);

        eventRepository.save(event);
    }


}
