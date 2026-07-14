package com.heapsteep.flight.controller;

import com.heapsteep.flight.model.Flight;
import com.heapsteep.flight.model.FlightBooking;
import com.heapsteep.flight.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
class FlightController {

    private final FlightService flightService;

    @GetMapping("/search")
    public List<Flight> searchFlights(@RequestParam String origin,
                                      @RequestParam String destination) {
        return flightService.searchFlights(origin, destination);
    }

    @PostMapping("/bookings")
    public FlightBooking bookFlight(@RequestParam String username,
                                    @RequestParam String flightNumber,
                                    @RequestParam
                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                    LocalDate travelDate) {
        return flightService.bookFlight(username, flightNumber, travelDate);
    }

    @GetMapping("/bookings")
    public List<FlightBooking> getBookings(@RequestParam String username) {
        return flightService.getBookings(username);
    }

    @PutMapping("/bookings/{id}/cancel")
    public FlightBooking cancelBooking(@PathVariable Long id) {
        return flightService.cancelBooking(id);
    }
}
