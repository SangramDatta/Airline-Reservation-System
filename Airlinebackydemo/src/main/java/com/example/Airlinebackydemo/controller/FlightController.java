
package com.example.Airlinebackydemo.controller;

import com.example.Airlinebackydemo.Entity.Flight;
import com.example.Airlinebackydemo.Repository.FlightRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "*")
public class FlightController {
    private final FlightRepository flightRepository;
    public FlightController(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    // Display fli
    @GetMapping
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    // new fli
    @PostMapping
    public ResponseEntity<?> addFlight(@RequestBody Flight flight) {
        if (flight.getFlightId() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Flight ID is required."));
        }
        if (flightRepository.existsById(flight.getFlightId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "This Flight ID already exists."));
        }
        Flight savedFlight = flightRepository.save(flight);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFlight);
    }
    // edit fli
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFlight(
            @PathVariable Long id,
            @RequestBody Flight updatedFlight) {

        return flightRepository.findById(id)
                .map(existingFlight -> {
                    existingFlight.setFlightName(
                            updatedFlight.getFlightName());
                    existingFlight.setDeparture(
                            updatedFlight.getDeparture());
                    existingFlight.setArrival(
                            updatedFlight.getArrival());
                    existingFlight.setDateOfFlight(
                            updatedFlight.getDateOfFlight());
                    existingFlight.setDuration(
                            updatedFlight.getDuration());
                    existingFlight.setSeat(
                            updatedFlight.getSeat());
                    existingFlight.setFare(
                            updatedFlight.getFare());

                    Flight savedFlight =
                            flightRepository.save(existingFlight);

                    return ResponseEntity.ok((Object) savedFlight);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Flight not found.")));
    }

    // kill fli
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFlight(@PathVariable Long id) {
        if (!flightRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Flight not found."));
        }

        try {
            flightRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "error",
                            "This flight could not be deleted. It may have existing bookings."
                    ));
        }
    }
}
