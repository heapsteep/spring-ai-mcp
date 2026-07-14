package com.heapsteep.cab.mcp;

import com.heapsteep.cab.model.Cab;
import com.heapsteep.cab.model.CabBooking;
import com.heapsteep.cab.service.CabService;
import lombok.RequiredArgsConstructor;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
class CabMcpTools {

    private final CabService cabService;

    @McpTool(
            name = "bookCab",
            description = "Book a cab for a user in a city with pickup location, drop location and pickup time " +
                    "(ISO format yyyy-MM-ddTHH:mm:ss). For airport transfers use the airport as pickup location " +
                    "and the hotel name/address as drop location. Returns booking confirmation with driver details."
    )
    public String bookCab(@McpToolParam(description = "The user name") String username,
                          @McpToolParam(description = "The city where the cab is needed, e.g. Goa") String city,
                          @McpToolParam(description = "Pickup location, e.g. Goa Airport") String pickupLocation,
                          @McpToolParam(description = "Drop location, e.g. hotel name or address") String dropLocation,
                          @McpToolParam(description = "Pickup time in ISO format yyyy-MM-ddTHH:mm:ss") String pickupTime) {
        CabBooking booking = cabService.bookCab(username, city, pickupLocation,
                dropLocation, LocalDateTime.parse(pickupTime));
        Cab cab = cabService.getCab(booking.getCabId());

        return "Cab booked. Booking id: %d, driver %s (%s) in %s, pickup at '%s' on %s, drop at '%s'."
                .formatted(booking.getId(), cab.getDriverName(), cab.getCabType(), cab.getCity(),
                        booking.getPickupLocation(), booking.getPickupTime(), booking.getDropLocation());
    }

    @McpTool(
            name = "getCabBookings",
            description = "Get all cab bookings for a user"
    )
    public List<CabBooking> getCabBookings(@McpToolParam(description = "The user name") String username) {
        return cabService.getBookings(username);
    }

    @McpTool(
            name = "cancelCabBooking",
            description = "Cancel a cab booking by its booking id"
    )
    public String cancelCabBooking(@McpToolParam(description = "The cab booking id") Long bookingId) {
        CabBooking booking = cabService.cancelBooking(bookingId);
        return "Cab booking %d is now %s".formatted(booking.getId(), booking.getStatus());
    }
}
