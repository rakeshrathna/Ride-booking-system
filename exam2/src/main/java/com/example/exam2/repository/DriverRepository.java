package com.example.exam2.repository;

import com.example.exam2.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DriverRepository
        extends JpaRepository<Driver, Long> {

    @Query(value = "SELECT d.id, d.name, SUM(r.fare) AS total_earnings " +
            "FROM driver d " +
            "JOIN ride r ON d.id = r.driver_id " +
            "WHERE r.status = 'Completed' " +
            "GROUP BY d.id, d.name " +
            "ORDER BY total_earnings DESC", nativeQuery = true)
    List<Object[]> findDriverEarnings();
}
