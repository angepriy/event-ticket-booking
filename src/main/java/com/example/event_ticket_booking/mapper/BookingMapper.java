package com.example.event_ticket_booking.mapper;

import com.example.event_ticket_booking.dto.BookingSummaryResponseDto;
import com.example.event_ticket_booking.dto.CreateBookingResponseDto;
import com.example.event_ticket_booking.dto.TicketResponseDto;
import com.example.event_ticket_booking.entity.Booking;
import com.example.event_ticket_booking.entity.Ticket;
import com.example.event_ticket_booking.entity.TicketStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookingMapper {

    public CreateBookingResponseDto mapToDto(Booking booking) {

        CreateBookingResponseDto responseDto =
                new CreateBookingResponseDto();

        responseDto.setId(booking.getId());
        responseDto.setUserId(booking.getUser().getId());
        responseDto.setEventId(booking.getEvent().getId());
        responseDto.setTotalAmount(booking.getTotalAmount());
        responseDto.setPaymentStatus(
                booking.getPaymentStatus()
        );
        responseDto.setBookingStatus(
                booking.getBookingStatus()
        );
        responseDto.setBookingDate(
                booking.getBookingDate()
        );

        int activeTicketCount = (int) booking.getTickets()
                .stream()
                .filter(ticket ->
                        ticket.getTicketStatus()
                                == TicketStatus.ACTIVE)
                .count();

        responseDto.setTicketCount(activeTicketCount);

        List<TicketResponseDto> tickets =
                booking.getTickets()
                        .stream()
                        .map(this::mapTicketToDto)
                        .toList();

        responseDto.setTickets(tickets);

        return responseDto;
    }

    private TicketResponseDto mapTicketToDto(Ticket ticket) {

        TicketResponseDto responseDto =
                new TicketResponseDto();

        responseDto.setId(ticket.getId());
        responseDto.setTicketNumber(
                ticket.getTicketNumber()
        );
        responseDto.setAttendeeName(
                ticket.getAttendeeName()
        );
        responseDto.setAttendeeEmail(
                ticket.getAttendeeEmail()
        );
        responseDto.setTicketStatus(
                ticket.getTicketStatus()
        );

        return responseDto;
    }
    public BookingSummaryResponseDto mapToSummaryDto(Booking booking) {

        BookingSummaryResponseDto responseDto =
                new BookingSummaryResponseDto();

        responseDto.setId(booking.getId());
        responseDto.setUserId(booking.getUser().getId());
        responseDto.setEventId(booking.getEvent().getId());
        responseDto.setTotalAmount(booking.getTotalAmount());
        responseDto.setPaymentStatus(booking.getPaymentStatus());
        responseDto.setBookingStatus(booking.getBookingStatus());

        int activeTicketCount = (int) booking.getTickets()
                .stream()
                .filter(ticket ->
                        ticket.getTicketStatus() == TicketStatus.ACTIVE)
                .count();

        responseDto.setTicketCount(activeTicketCount);

        return responseDto;
    }
}