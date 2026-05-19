package com.example.exam2.service;

import com.example.exam2.entity.Driver;
import com.example.exam2.entity.Ride;
import com.example.exam2.repository.DriverRepository;
import com.example.exam2.repository.RideRepository;
import com.example.exam2.repository.RiderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private RiderRepository riderRepository;

    @Autowired
    private DriverRepository driverRepository;

    public Ride requestRide(Ride ride) {

        riderRepository.findById(ride.getRiderId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Rider not found"));

        Driver selectedDriver = null;

        List<Driver> drivers =
                driverRepository.findAll();

        for (Driver driver : drivers) {

            if (driver.getAvailabilityStatus()
                    .equalsIgnoreCase("AVAILABLE")) {

                selectedDriver = driver;
                break;
            }
        }

        if (selectedDriver == null) {

            throw new RuntimeException(
                    "No available driver");
        }

        List<Ride> driverActiveRides =
                rideRepository.findByDriverId(selectedDriver.getId());

        for (Ride existingRide : driverActiveRides) {
            String status = existingRide.getStatus();
            if (status.equalsIgnoreCase("Requested")
                    || status.equalsIgnoreCase("Accepted")
                    || status.equalsIgnoreCase("Ongoing")) {
                throw new IllegalStateException(
                        "Driver already has an active ride");
            }
        }

        ride.setDriverId(selectedDriver.getId());

        double baseFare =
                ride.getDistance() * 10;

        long availableDrivers =
                drivers.stream()
                        .filter(driver ->
                                driver.getAvailabilityStatus()
                                        .equalsIgnoreCase("AVAILABLE"))
                        .count();

        double surgeMultiplier = 1.0;

        if (availableDrivers < 2) {
            surgeMultiplier = 1.5;
        }

        double finalFare =
                baseFare * surgeMultiplier;

        ride.setFare(finalFare);

        ride.setStatus("Requested");

        selectedDriver.setAvailabilityStatus("BUSY");

        driverRepository.save(selectedDriver);

        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride updateRideStatus(
            Long rideId,
            String status) {

        Ride ride =
                rideRepository.findById(rideId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Ride not found"));

        if (ride.getStatus()
                .equalsIgnoreCase("Completed")) {

            throw new IllegalStateException(
                    "Completed ride cannot change");
        }

        if (ride.getStatus()
                .equalsIgnoreCase("Requested")
                && !status.equalsIgnoreCase("Accepted")) {

            throw new IllegalStateException(
                    "Requested can move only to Accepted");
        }

        if (ride.getStatus()
                .equalsIgnoreCase("Accepted")
                && !status.equalsIgnoreCase("Ongoing")) {

            throw new IllegalStateException(
                    "Accepted can move only to Ongoing");
        }

        if (ride.getStatus()
                .equalsIgnoreCase("Ongoing")
                && !status.equalsIgnoreCase("Completed")) {

            throw new IllegalStateException(
                    "Ongoing can move only to Completed");
        }

        ride.setStatus(status);

        if (status.equalsIgnoreCase("Completed")) {

            Driver driver =
                    driverRepository.findById(
                            ride.getDriverId())
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Driver not found"));

            driver.setAvailabilityStatus("AVAILABLE");

            driverRepository.save(driver);
        }

        return rideRepository.save(ride);
    }

    public Ride cancelRide(Long rideId) {

        Ride ride =
                rideRepository.findById(rideId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Ride not found"));

        if (ride.getStatus()
                .equalsIgnoreCase("Ongoing")
                || ride.getStatus()
                .equalsIgnoreCase("Completed")) {

            throw new IllegalStateException(
                    "Ride cannot be cancelled");
        }

        ride.setStatus("Cancelled");

        Driver driver =
                driverRepository.findById(
                        ride.getDriverId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Driver not found"));

        driver.setAvailabilityStatus("AVAILABLE");

        driverRepository.save(driver);

        return rideRepository.save(ride);
    }
}
