package com.heapsteep.flight.repository;

import com.heapsteep.flight.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findByOriginIgnoreCaseAndDestinationIgnoreCase(String origin, String destination);

    Optional<Flight> findByFlightNumberIgnoreCase(String flightNumber);
}
