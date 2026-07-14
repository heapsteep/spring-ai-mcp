package com.heapsteep.cab.controller;

import com.heapsteep.cab.model.Cab;
import com.heapsteep.cab.model.CabBooking;
import com.heapsteep.cab.service.CabService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/cabs")
@RequiredArgsConstructor
class CabController {

    private final CabService cabService;

    @GetMapping("/available")
    public List<Cab> getAvailableCabs(@RequestParam String city) {
        return cabService.getAvailableCabs(city);
    }

    @PostMapping("/bookings")
    public CabBooking bookCab(@RequestParam String username,
                              @RequestParam String city,
                              @RequestParam String pickupLocation,
                              @RequestParam String dropLocation,
                              @RequestParam
                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                              LocalDateTime pickupTime) {
        return cabService.bookCab(username, city, pickupLocation, dropLocation, pickupTime);
    }

    @GetMapping("/bookings")
    public List<CabBooking> getBookings(@RequestParam String username) {
        return cabService.getBookings(username);
    }

    @PutMapping("/bookings/{id}/cancel")
    public CabBooking cancelBooking(@PathVariable Long id) {
        return cabService.cancelBooking(id);
    }
}
