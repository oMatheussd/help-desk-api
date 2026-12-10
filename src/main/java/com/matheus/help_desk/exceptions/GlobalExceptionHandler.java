package com.matheus.help_desk.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<String> ticketNotFound(TicketNotFoundException exception) {
        String message = exception.getMessage();

        return ResponseEntity.status(404).body(message);
    }
}
