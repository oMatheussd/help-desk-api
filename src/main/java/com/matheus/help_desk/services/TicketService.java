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

    public List<Ticket> listTickets() {
        return tickets;
    }

    public Ticket findById(Long id) {
        for (Ticket ticket : tickets) {
            if (id.equals(ticket.getId())) {
                return ticket;
            }
        }
        return null;
    }

    public Ticket updateTicket(Long id, Ticket updatedData) {
        Ticket ticket = findById(id);

        ticket.setTitle(updatedData.getTitle());
        ticket.setDescription(updatedData.getDescription());
        ticket.setRequester(updatedData.getRequester());
        ticket.setPriority(updatedData.getPriority());
        ticket.setStatus(updatedData.getStatus());

        return ticket;
    }

    public void deleteTicket(Long id) {
        Ticket ticket = findById(id);
        tickets.remove(ticket);
    }
}
