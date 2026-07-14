package com.heapsteep.hotel.repository;

import com.heapsteep.hotel.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByCityIgnoreCase(String city);

    Optional<Hotel> findByNameIgnoreCase(String name);
}
