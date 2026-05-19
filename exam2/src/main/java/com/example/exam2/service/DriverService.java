package com.example.exam2.service;

import com.example.exam2.entity.Driver;
import com.example.exam2.entity.DriverEarnings;
import com.example.exam2.entity.Ride;
import com.example.exam2.repository.DriverRepository;
import com.example.exam2.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private RideRepository rideRepository;

    public Driver addDriver(Driver driver) {

        if (driver.getName() == null ||
                driver.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Driver name required");
        }

        if (driver.getVehicleNumber() == null ||
                driver.getVehicleNumber().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Vehicle number required");
        }

        if (driver.getAvailabilityStatus() == null) {
            driver.setAvailabilityStatus("AVAILABLE");
        }

        return driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver updateAvailability(
            Long driverId,
            String status) {

        Driver driver =
                driverRepository.findById(driverId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Driver not found"));

        if (status.equalsIgnoreCase("AVAILABLE")) {

            List<Ride> rides =
                    rideRepository.findByDriverId(driverId);

            for (Ride ride : rides) {

                if (ride.getStatus()
                        .equalsIgnoreCase("Accepted")
                        || ride.getStatus()
                        .equalsIgnoreCase("Ongoing")) {

                    throw new IllegalStateException(
                            "Driver has active ride");
                }
            }
        }

        driver.setAvailabilityStatus(status);

        return driverRepository.save(driver);
    }

    public List<DriverEarnings> getDriverEarnings() {
        List<Object[]> results = driverRepository.findDriverEarnings();
        return results.stream()
                .map(row -> new DriverEarnings(
                        ((Number) row[0]).longValue(),
                        (String) row[1],
                        row[2] != null ? ((Number) row[2]).doubleValue() : 0.0))
                .collect(Collectors.toList());
    }
}
