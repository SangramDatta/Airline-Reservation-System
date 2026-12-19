package com.example.Airlinebackydemo.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
@Table(name = "flight_table")
public class Flight{
    @Id
    @Column(name = "Flight_id")
    private Long flightId;

    @Column(name = "Flight_name")
    private String flightName;

    @Column(name = "Arrival")
    private String arrival;

    @Column(name = "Departure")
    private String departure;

    @Column(name = "Duration")
    private Integer duration;

    @Column(name = "SEAT")
    private String seat;

    @Column(name = "Date_of_Flight")
    private LocalDate dateOfFlight;

    @Column(name = "Fare")
    private BigDecimal fare;

    public Flight() {}

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public String getFlightName() {
        return flightName;
    }

    public void setFlightName(String flightName) {
        this.flightName = flightName;
    }

    public String getArrival() {
        return arrival;
    }

    public void setArrival(String arrival) {
        this.arrival = arrival;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public LocalDate getDateOfFlight() {
        return dateOfFlight;
    }

    public void setDateOfFlight(LocalDate dateOfFlight) {
        this.dateOfFlight = dateOfFlight;
    }

    public BigDecimal getFare() {return fare; }

    public void setFare(BigDecimal fare) {this.fare = fare;}
}
