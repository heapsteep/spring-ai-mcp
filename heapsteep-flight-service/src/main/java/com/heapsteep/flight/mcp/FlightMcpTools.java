package com.heapsteep.flight.mcp;

import com.heapsteep.flight.model.Flight;
import com.heapsteep.flight.model.FlightBooking;
import com.heapsteep.flight.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
class FlightMcpTools {

    private final FlightService flightService;

    @McpTool(
            name = "searchFlights",
            description = "Search available flights between two cities. Returns flight number, departure/arrival time, price and seats available."
    )
    public String searchFlights(@McpToolParam(description = "Origin city, e.g. Delhi") String origin,
                                @McpToolParam(description = "Destination city, e.g. Goa") String destination) {
        List<Flight> flights = flightService.searchFlights(origin, destination);

        if (flights.isEmpty()) {
            return "No flights found from " + origin + " to " + destination;
        }

        return flights.stream()
                .map(f -> "Flight %s: %s -> %s, departs %s, arrives %s, price INR %s, seats available %d"
                        .formatted(f.getFlightNumber(), f.getOrigin(), f.getDestination(),
                                f.getDepartureTime(), f.getArrivalTime(), f.getPrice(), f.getSeatsAvailable()))
                .collect(Collectors.joining("\n"));
    }

    @McpTool(
            name = "bookFlight",
            description = "Book a flight for a user on a specific travel date (ISO-8601 yyyy-MM-dd). " +
                    "Use searchFlights first to find a valid flight number. " +
                    "Returns booking confirmation with booking id, destination city and arrival time."
    )
    public String bookFlight(@McpToolParam(description = "The user name") String username,
                             @McpToolParam(description = "The flight number, e.g. AI101") String flightNumber,
                             @McpToolParam(description = "The travel date in yyyy-MM-dd format") String travelDate) {
        FlightBooking booking = flightService.bookFlight(username, flightNumber, LocalDate.parse(travelDate));
        Flight flight = flightService.getFlightByNumber(flightNumber);

        return "Flight booked. Booking id: %d, flight %s from %s to %s on %s, departs %s, arrives %s in %s."
                .formatted(booking.getId(), flight.getFlightNumber(), flight.getOrigin(),
                        flight.getDestination(), booking.getTravelDate(),
                        flight.getDepartureTime(), flight.getArrivalTime(), flight.getDestination());
    }

    @McpTool(
            name = "getFlightBookings",
            description = "Get all flight bookings for a user"
    )
    public List<FlightBooking> getFlightBookings(@McpToolParam(description = "The user name") String username) {
        return flightService.getBookings(username);
    }

    @McpTool(
            name = "cancelFlightBooking",
            description = "Cancel a flight booking by its booking id"
    )
    public String cancelFlightBooking(@McpToolParam(description = "The flight booking id") Long bookingId) {
        FlightBooking booking = flightService.cancelBooking(bookingId);
        return "Flight booking %d is now %s".formatted(booking.getId(), booking.getStatus());
    }
}
