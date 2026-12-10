package com.matheus.help_desk.controllers;

import com.matheus.help_desk.enums.TicketPriority;
import com.matheus.help_desk.enums.TicketStatus;
import com.matheus.help_desk.models.Ticket;
import com.matheus.help_desk.services.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TicketController {

    public final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<Ticket>> listTickets(
            @RequestParam(name = "status", required = false)TicketStatus status,
            @RequestParam(name = "priority", required = false)TicketPriority priority) {

        return ResponseEntity.ok(ticketService.listTickets(status, priority));
    }

    @GetMapping("/tickets/{id}")
    public ResponseEntity<Ticket> findById(@PathVariable Long id) {
        Ticket ticket = ticketService.findById(id);
        return ResponseEntity.ok().body(ticket);
    }

    @PostMapping("/tickets")
    public ResponseEntity<Ticket> addTicket(@Valid @RequestBody Ticket ticket) {
        Ticket newTicket = ticketService.addTicket(ticket);
        return ResponseEntity.status(201).body(newTicket);
    }

    @PutMapping("/tickets/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id, @Valid @RequestBody Ticket ticket) {
        return ResponseEntity.ok(ticketService.updateTicket(id, ticket));
    }

    @DeleteMapping("/tickets/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}
