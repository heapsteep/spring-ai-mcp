package com.heapsteep.hotel.controller;

import com.heapsteep.hotel.model.Hotel;
import com.heapsteep.hotel.model.HotelBooking;
import com.heapsteep.hotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
class HotelController {

    private final HotelService hotelService;

    @GetMapping("/search")
    public List<Hotel> searchHotels(@RequestParam String city) {
        return hotelService.searchHotels(city);
    }

    @PostMapping("/bookings")
    public HotelBooking bookHotel(@RequestParam String username,
                                  @RequestParam String hotelName,
                                  @RequestParam
                                  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                  LocalDate checkIn,
                                  @RequestParam
                                  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                  LocalDate checkOut) {
        return hotelService.bookHotel(username, hotelName, checkIn, checkOut);
    }

    @GetMapping("/bookings")
    public List<HotelBooking> getBookings(@RequestParam String username) {
        return hotelService.getBookings(username);
    }

    @PutMapping("/bookings/{id}/cancel")
    public HotelBooking cancelBooking(@PathVariable Long id) {
        return hotelService.cancelBooking(id);
    }
}
