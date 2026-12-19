package com.example.Airlinebackydemo.Repository;

import com.example.Airlinebackydemo.Entity.Ticket_booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface Ticket_bookingRepository
     extends JpaRepository<Ticket_booking, Long> {
    List<Ticket_booking> findByCustomerId (Long customerId);
    }
;

