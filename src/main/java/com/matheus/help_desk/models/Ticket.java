package com.matheus.help_desk.models;

import com.matheus.help_desk.enums.TicketPriority;
import com.matheus.help_desk.enums.TicketStatus;
import jakarta.validation.constraints.NotBlank;

public class Ticket {

    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String description;
    @NotBlank
    private String requester;
    private boolean deleted = false;

    private TicketPriority priority;
    private TicketStatus status = TicketStatus.OPEN;

    public Ticket() {
    }

    public Ticket(String title, String description, String requester, TicketPriority priority) {
        this.title = title;
        this.description = description;
        this.requester = requester;
        this.priority = priority;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequester() {
        return requester;
    }

    public void setRequester(String requester) {
        this.requester = requester;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
