
package com.example.Airlinebackydemo.Repository;

import com.example.Airlinebackydemo.Entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository
        extends JpaRepository<Flight, Long> {
}
