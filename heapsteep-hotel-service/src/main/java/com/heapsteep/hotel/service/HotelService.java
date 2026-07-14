package com.heapsteep.hotel.service;

import com.heapsteep.hotel.model.BookingStatus;
import com.heapsteep.hotel.model.Hotel;
import com.heapsteep.hotel.model.HotelBooking;
import com.heapsteep.hotel.repository.HotelBookingRepository;
import com.heapsteep.hotel.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelBookingRepository hotelBookingRepository;

    public List<Hotel> searchHotels(String city) {
        return hotelRepository.findByCityIgnoreCase(city);
    }

    public Hotel getHotelByName(String name) {
        return hotelRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new RuntimeException("Hotel not found: " + name));
    }

    @Transactional
    public HotelBooking bookHotel(String username, String hotelName, LocalDate checkIn, LocalDate checkOut) {
        Hotel hotel = getHotelByName(hotelName);

        if (hotel.getRoomsAvailable() <= 0) {
            throw new RuntimeException("No rooms available at " + hotelName);
        }

        hotel.setRoomsAvailable(hotel.getRoomsAvailable() - 1);
        hotelRepository.save(hotel);

        HotelBooking booking = HotelBooking.builder()
                .username(username)
                .hotelId(hotel.getId())
                .checkIn(checkIn)
                .checkOut(checkOut)
                .status(BookingStatus.BOOKED)
                .createdAt(LocalDateTime.now())
                .build();

        return hotelBookingRepository.save(booking);
    }

    public List<HotelBooking> getBookings(String username) {
        return hotelBookingRepository.findByUsername(username);
    }

    @Transactional
    public HotelBooking cancelBooking(Long bookingId) {
        HotelBooking booking = hotelBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        if (booking.getStatus() == BookingStatus.BOOKED) {
            booking.setStatus(BookingStatus.CANCELLED);
            booking = hotelBookingRepository.save(booking);

            Hotel hotel = hotelRepository.findById(booking.getHotelId())
                    .orElseThrow(() -> new RuntimeException("Hotel not found"));
            hotel.setRoomsAvailable(hotel.getRoomsAvailable() + 1);
            hotelRepository.save(hotel);
        }

        return booking;
    }
}
