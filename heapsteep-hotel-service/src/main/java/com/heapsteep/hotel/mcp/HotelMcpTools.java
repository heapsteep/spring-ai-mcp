package com.heapsteep.hotel.mcp;

import com.heapsteep.hotel.model.Hotel;
import com.heapsteep.hotel.model.HotelBooking;
import com.heapsteep.hotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
class HotelMcpTools {

    private final HotelService hotelService;

    @McpTool(
            name = "searchHotels",
            description = "Search available hotels in a city. Returns hotel name, address, price per night, rooms available and rating."
    )
    public String searchHotels(@McpToolParam(description = "The city to search hotels in, e.g. Goa") String city) {
        List<Hotel> hotels = hotelService.searchHotels(city);

        if (hotels.isEmpty()) {
            return "No hotels found in " + city;
        }

        return hotels.stream()
                .map(h -> "Hotel '%s' at %s, %s: INR %s per night, %d rooms available, rating %s"
                        .formatted(h.getName(), h.getAddress(), h.getCity(),
                                h.getPricePerNight(), h.getRoomsAvailable(), h.getRating()))
                .collect(Collectors.joining("\n"));
    }

    @McpTool(
            name = "bookHotel",
            description = "Book a hotel room for a user with check-in and check-out dates (ISO-8601 yyyy-MM-dd). " +
                    "Use searchHotels first to find a valid hotel name. " +
                    "Returns booking confirmation with booking id and the hotel address (useful as a cab drop location)."
    )
    public String bookHotel(@McpToolParam(description = "The user name") String username,
                            @McpToolParam(description = "The exact hotel name, e.g. Sea Breeze Inn") String hotelName,
                            @McpToolParam(description = "Check-in date in yyyy-MM-dd format") String checkInDate,
                            @McpToolParam(description = "Check-out date in yyyy-MM-dd format") String checkOutDate) {
        HotelBooking booking = hotelService.bookHotel(username, hotelName,
                LocalDate.parse(checkInDate), LocalDate.parse(checkOutDate));
        Hotel hotel = hotelService.getHotelByName(hotelName);

        return "Hotel booked. Booking id: %d, hotel '%s' at %s, %s, check-in %s, check-out %s."
                .formatted(booking.getId(), hotel.getName(), hotel.getAddress(), hotel.getCity(),
                        booking.getCheckIn(), booking.getCheckOut());
    }

    @McpTool(
            name = "getHotelBookings",
            description = "Get all hotel bookings for a user"
    )
    public List<HotelBooking> getHotelBookings(@McpToolParam(description = "The user name") String username) {
        return hotelService.getBookings(username);
    }

    @McpTool(
            name = "cancelHotelBooking",
            description = "Cancel a hotel booking by its booking id"
    )
    public String cancelHotelBooking(@McpToolParam(description = "The hotel booking id") Long bookingId) {
        HotelBooking booking = hotelService.cancelBooking(bookingId);
        return "Hotel booking %d is now %s".formatted(booking.getId(), booking.getStatus());
    }
}
