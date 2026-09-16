package com.example.event_ticket_booking.controller;


import com.example.event_ticket_booking.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelTicket(
            @PathVariable Long id) {

        ticketService.cancelTicket(id);

        return ResponseEntity.ok(
                "Ticket cancelled successfully"
        );
    }
}
