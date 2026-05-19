package com.example.exam2.repository;

import com.example.exam2.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository
        extends JpaRepository<Ride, Long> {

    List<Ride> findByDriverId(Long driverId);
}
