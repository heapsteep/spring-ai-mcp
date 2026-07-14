package com.heapsteep.hotel.repository;

import com.heapsteep.hotel.model.HotelBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelBookingRepository extends JpaRepository<HotelBooking, Long> {

    List<HotelBooking> findByUsername(String username);
}
