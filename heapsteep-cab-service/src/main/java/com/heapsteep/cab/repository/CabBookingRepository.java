package com.heapsteep.cab.repository;

import com.heapsteep.cab.model.CabBooking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CabBookingRepository extends JpaRepository<CabBooking, Long> {

    List<CabBooking> findByUsername(String username);
}
