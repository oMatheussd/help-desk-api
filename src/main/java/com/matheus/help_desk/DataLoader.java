
package com.matheus.help_desk;

import com.matheus.help_desk.enums.TicketPriority;
import com.matheus.help_desk.models.Ticket;
import com.matheus.help_desk.services.TicketService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.matheus.help_desk.enums.TicketStatus;

@Component
public class DataLoader implements CommandLineRunner {

    private final TicketService ticketService;

    public DataLoader(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @Override
    public void run(String... args) {

        Ticket ticket1 = new Ticket(
                "Computador não liga",
                "Computador não apresenta sinal de energia.",
                "Matheus",
                TicketPriority.HIGH
        );

        Ticket ticket2 = new Ticket(
                "Internet instável",
                "Conexão cai frequentemente.",
                "João",
                TicketPriority.MEDIUM
        );

        Ticket ticket3 = new Ticket(
                "Acesso ao sistema",
                "Não consigo acessar o sistema interno.",
                "Maria",
                TicketPriority.LOW
        );

        Ticket ticket4 = new Ticket(
                "Erro no financeiro",
                "Sistema apresenta erro ao gerar relatório.",
                "Carlos",
                TicketPriority.HIGH
        );

        Ticket ticket5 = new Ticket(
                "Problema no teclado",
                "Algumas teclas não estão funcionando.",
                "Ana",
                TicketPriority.LOW
        );

        Ticket ticket6 = new Ticket(
                "Impressora sem conexão",
                "Impressora não aparece na rede.",
                "Pedro",
                TicketPriority.MEDIUM
        );

        ticketService.addTicket(ticket1);
        ticketService.addTicket(ticket2);
        ticketService.addTicket(ticket3);
        ticketService.addTicket(ticket4);
        ticketService.addTicket(ticket5);
        ticketService.addTicket(ticket6);

        // Alterando os status de alguns chamados
        ticket2.setStatus(TicketStatus.IN_PROGRESS);
        ticket3.setStatus(TicketStatus.RESOLVED);
        ticket4.setStatus(TicketStatus.IN_PROGRESS);
        ticket5.setStatus(TicketStatus.RESOLVED);

        System.out.println("Tickets de teste cadastrados!");
    }
}
