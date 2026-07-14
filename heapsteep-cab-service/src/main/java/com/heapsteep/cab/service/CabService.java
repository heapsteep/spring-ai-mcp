package com.heapsteep.cab.service;

import com.heapsteep.cab.model.BookingStatus;
import com.heapsteep.cab.model.Cab;
import com.heapsteep.cab.model.CabBooking;
import com.heapsteep.cab.repository.CabBookingRepository;
import com.heapsteep.cab.repository.CabRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CabService {

    private final CabRepository cabRepository;
    private final CabBookingRepository cabBookingRepository;

    public List<Cab> getAvailableCabs(String city) {
        return cabRepository.findByCityIgnoreCaseAndAvailableTrue(city);
    }

    @Transactional
    public CabBooking bookCab(String username, String city, String pickupLocation,
                              String dropLocation, LocalDateTime pickupTime) {

        Cab cab = getAvailableCabs(city).stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No cabs available in " + city));

        cab.setAvailable(false);
        cabRepository.save(cab);

        CabBooking booking = CabBooking.builder()
                .username(username)
                .cabId(cab.getId())
                .pickupLocation(pickupLocation)
                .dropLocation(dropLocation)
                .pickupTime(pickupTime)
                .status(BookingStatus.BOOKED)
                .createdAt(LocalDateTime.now())
                .build();

        return cabBookingRepository.save(booking);
    }

    public Cab getCab(Long cabId) {
        return cabRepository.findById(cabId)
                .orElseThrow(() -> new RuntimeException("Cab not found: " + cabId));
    }

    public List<CabBooking> getBookings(String username) {
        return cabBookingRepository.findByUsername(username);
    }

    @Transactional
    public CabBooking cancelBooking(Long bookingId) {
        CabBooking booking = cabBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        if (booking.getStatus() == BookingStatus.BOOKED) {
            booking.setStatus(BookingStatus.CANCELLED);
            booking = cabBookingRepository.save(booking);

            Cab cab = getCab(booking.getCabId());
            cab.setAvailable(true);
            cabRepository.save(cab);
        }

        return booking;
    }
}
