package com.matheus.help_desk.services;

import com.matheus.help_desk.enums.TicketPriority;
import com.matheus.help_desk.enums.TicketStatus;
import com.matheus.help_desk.exceptions.TicketNotFoundException;
import com.matheus.help_desk.models.Ticket;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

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

    public List<Ticket> listTickets(TicketStatus status, TicketPriority priority) {
        Stream<Ticket> stream = tickets.stream();

        stream = stream.filter(ticket -> !ticket.isDeleted());

        if (status != null) {
            stream = stream.filter(ticket -> ticket.getStatus() == status);
        }

        if (priority != null) {

            stream = stream.filter(ticket -> ticket.getPriority() == priority);
        }

        return stream.toList();
    }

    public Ticket findById(Long id) {
        for (Ticket ticket : tickets) {
            if (id.equals(ticket.getId()) && !ticket.isDeleted()) {
                return ticket;
            }
        }
        throw  new TicketNotFoundException("Ticket não encontrado.");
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
        ticket.setDeleted(true);
    }
}
