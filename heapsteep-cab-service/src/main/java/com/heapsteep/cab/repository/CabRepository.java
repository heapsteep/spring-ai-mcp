package com.heapsteep.cab.repository;

import com.heapsteep.cab.model.Cab;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CabRepository extends JpaRepository<Cab, Long> {

    List<Cab> findByCityIgnoreCaseAndAvailableTrue(String city);
}
