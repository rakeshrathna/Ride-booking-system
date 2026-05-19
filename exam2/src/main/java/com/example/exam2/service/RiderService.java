package com.example.exam2.service;

import com.example.exam2.entity.Rider;
import com.example.exam2.repository.RiderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiderService {

    @Autowired
    private RiderRepository riderRepository;

    public Rider addRider(Rider rider) {

        if (rider.getName() == null ||
                rider.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Rider name required");
        }

        if (rider.getPhone() == null ||
                rider.getPhone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Phone number required");
        }

        return riderRepository.save(rider);
    }

    public List<Rider> getAllRiders() {
        return riderRepository.findAll();
    }

    public Rider getRiderById(Long id) {

        return riderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Rider not found"));
    }
}
