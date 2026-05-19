package com.example.exam2.repository;

import com.example.exam2.entity.Rider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiderRepository
        extends JpaRepository<Rider, Long> {
}
