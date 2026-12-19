
package com.example.Airlinebackydemo.Services;

import com.example.Airlinebackydemo.Entity.Ticket_booking;
import com.example.Airlinebackydemo.Repository.Ticket_bookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class Ticket_bookingServices {

    private final Ticket_bookingRepository ticketBookingRepository;

    public Ticket_bookingServices(
            Ticket_bookingRepository ticketBookingRepository) {
        this.ticketBookingRepository = ticketBookingRepository;
    }
    // Get bookings belonging to a customer
    public List<Ticket_booking> getBookingsByCustomer(Long customerId) {
        return ticketBookingRepository.findByCustomerId(customerId);
    }

    // find all tickits
    public List<Ticket_booking> getAllTicketBooking() {
        return ticketBookingRepository.findAll();
    }
    // for one user
    public Ticket_booking createTicket(Ticket_booking ticket) {
        return ticketBookingRepository.save(ticket);
    }

    // for many user
    @Transactional
    public List<Ticket_booking> createMultipleTickets(
            List<Ticket_booking> passengers) {

        if (passengers == null || passengers.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one passenger is required.");
        }

        if (passengers.size() > 9) {
            throw new IllegalArgumentException(
                    "A maximum of 9 passengers is allowed.");
        }

        for (Ticket_booking ticket : passengers) {
            if (ticket.getCustomerId() == null
                    || ticket.getFlightId() == null) {
                throw new IllegalArgumentException(
                        "Customer ID and Flight ID are required.");
            }
            if (ticket.getFirstName() == null
                    || ticket.getFirstName().isBlank()
                    || ticket.getLastName() == null
                    || ticket.getLastName().isBlank()) {
                throw new IllegalArgumentException(
                        "Each passenger must have a first and last name.");
            }

            if (ticket.getSeatNumber() == null
                    || ticket.getSeatNumber().isBlank()) {
                throw new IllegalArgumentException(
                        "Each passenger must have a seat number.");
            }
        }
        return ticketBookingRepository.saveAll(passengers);
    }
    // find ticket by ID
    public Ticket_booking getTicketById(Long ticketId) {
        return ticketBookingRepository.findById(ticketId)
                .orElse(null);
    }
    // Delete
    public void deleteTicket(Long ticketId) {
        ticketBookingRepository.deleteById(ticketId);
    }
}
