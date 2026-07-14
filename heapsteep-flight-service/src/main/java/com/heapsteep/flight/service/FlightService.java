package com.heapsteep.flight.service;

import com.heapsteep.flight.model.BookingStatus;
import com.heapsteep.flight.model.Flight;
import com.heapsteep.flight.model.FlightBooking;
import com.heapsteep.flight.repository.FlightBookingRepository;
import com.heapsteep.flight.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final FlightBookingRepository flightBookingRepository;

    public List<Flight> searchFlights(String origin, String destination) {
        return flightRepository.findByOriginIgnoreCaseAndDestinationIgnoreCase(origin, destination);
    }

    public Flight getFlightByNumber(String flightNumber) {
        return flightRepository.findByFlightNumberIgnoreCase(flightNumber)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightNumber));
    }

    @Transactional
    public FlightBooking bookFlight(String username, String flightNumber, LocalDate travelDate) {
        Flight flight = getFlightByNumber(flightNumber);

        if (flight.getSeatsAvailable() <= 0) {
            throw new RuntimeException("No seats available on flight " + flightNumber);
        }

        flight.setSeatsAvailable(flight.getSeatsAvailable() - 1);
        flightRepository.save(flight);

        FlightBooking booking = FlightBooking.builder()
                .username(username)
                .flightId(flight.getId())
                .travelDate(travelDate)
                .status(BookingStatus.BOOKED)
                .createdAt(LocalDateTime.now())
                .build();

        return flightBookingRepository.save(booking);
    }

    public List<FlightBooking> getBookings(String username) {
        return flightBookingRepository.findByUsername(username);
    }

    @Transactional
    public FlightBooking cancelBooking(Long bookingId) {
        FlightBooking booking = flightBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        if (booking.getStatus() == BookingStatus.BOOKED) {
            booking.setStatus(BookingStatus.CANCELLED);
            booking = flightBookingRepository.save(booking);

            Flight flight = flightRepository.findById(booking.getFlightId())
                    .orElseThrow(() -> new RuntimeException("Flight not found"));
            flight.setSeatsAvailable(flight.getSeatsAvailable() + 1);
            flightRepository.save(flight);
        }

        return booking;
    }
}
