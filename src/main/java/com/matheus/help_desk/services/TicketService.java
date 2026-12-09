package com.matheus.help_desk.services;

import com.matheus.help_desk.models.Ticket;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {

    private Long nextID = 1L;

    private final List<Ticket> tickets = new ArrayList<>();

    public Ticket addTicket(Ticket ticket) {
        ticket.setId(nextID);
        nextID++;
        tickets.add(ticket);

        return ticket;
    }
}
