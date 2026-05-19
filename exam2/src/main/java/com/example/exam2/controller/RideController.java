package com.example.exam2.controller;

import com.example.exam2.entity.Ride;
import com.example.exam2.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping
    public ResponseEntity<?> requestRide(
            @RequestBody Ride ride) {

        try {

            return new ResponseEntity<>(
                    rideService.requestRide(ride),
                    HttpStatus.CREATED);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Ride>>
    getAllRides() {

        return new ResponseEntity<>(
                rideService.getAllRides(),
                HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        try {

            return new ResponseEntity<>(
                    rideService.updateRideStatus(
                            id,
                            status),
                    HttpStatus.OK);

        } catch (IllegalStateException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.CONFLICT);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/cancel/{id}")
    public ResponseEntity<?> cancelRide(
            @PathVariable Long id) {

        try {

            return new ResponseEntity<>(
                    rideService.cancelRide(id),
                    HttpStatus.OK);

        } catch (IllegalStateException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.CONFLICT);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.NOT_FOUND);
        }
    }
}
