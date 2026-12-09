package com.matheus.help_desk.controllers;

import com.matheus.help_desk.models.Ticket;
import com.matheus.help_desk.services.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketController {

    public final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/tickets")
    public ResponseEntity<Ticket> addTicket(@Valid @RequestBody Ticket ticket) {
        Ticket newTicket = ticketService.addTicket(ticket);
        return ResponseEntity.status(201).body(newTicket);
    }
}
