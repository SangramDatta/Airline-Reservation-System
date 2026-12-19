package com.example.Airlinebackydemo.controller;

import com.example.Airlinebackydemo.Entity.Ticket_booking;
import com.example.Airlinebackydemo.Services.Ticket_bookingServices;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/ticketbooking")
public class Ticket_bookingcontroller {
    private final Ticket_bookingServices ticketBookingServices;
    public Ticket_bookingcontroller(
            Ticket_bookingServices ticketBookingServices) {
        this.ticketBookingServices = ticketBookingServices;
    }
    // tickets
    @GetMapping
    public List<Ticket_booking> getAllTicketBooking() {
        return ticketBookingServices.getAllTicketBooking();
    }
    // tickets for one Person
    @GetMapping("/customer/{customerId}")
    public List<Ticket_booking> getBookingsByCustomer(
            @PathVariable Long customerId) {
        return ticketBookingServices.getBookingsByCustomer(customerId);
    }
    // one ticket
    @GetMapping("/{ticketId}")
    public ResponseEntity<Ticket_booking> getTicketById(
            @PathVariable Long ticketId) {

        Ticket_booking ticket =
                ticketBookingServices.getTicketById(ticketId);

        if (ticket == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ticket);
    }

    @PostMapping
    public ResponseEntity<Ticket_booking> createTicket(
            @RequestBody Ticket_booking ticket) {

        Ticket_booking savedTicket =
                ticketBookingServices.createTicket(ticket);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedTicket);
    }

    // multi-passenger(fuck you)
    @PostMapping("/multiple")
    public ResponseEntity<?> createMultipleTickets(
            @RequestBody List<Ticket_booking> passengers) {

        try {
            List<Ticket_booking> savedTickets =
                    ticketBookingServices.createMultipleTickets(passengers);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(savedTickets);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest()
                    .body(ex.getMessage());
        }
    }

    // remove fli
    @DeleteMapping("/{ticketId}")
    public ResponseEntity<Void> deleteTicket(
            @PathVariable Long ticketId) {

        if (ticketBookingServices.getTicketById(ticketId) == null) {
            return ResponseEntity.notFound().build();
        }

        ticketBookingServices.deleteTicket(ticketId);
        return ResponseEntity.noContent().build();
    }
}
